/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistService.java (fcm-service)
 * 설명        : 수금 등록 서비스
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
 * - 2026.01.16 : 정산취소(Unapply) 로직 추가
 */
package com.ocic.onerp.fcm.ar.receipt.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistDetailRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistHeaderRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistSaveRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistSrchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptRegistDetailResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptRegistListResponse;
import com.ocic.onerp.fcm.ar.receipt.mapper.ArReceiptsMapper;
import com.ocic.onerp.fcm.ar.receipt.mapper.ReceiptRegistMapper;
import com.ocic.onerp.fcm.ar.receipt.popup.service.ExcclcCanclPopupService;
import com.ocic.onerp.fcm.ar.receipt.dto.request.UnapplyRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptApprovalRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReceiptRegistService {

    private final ReceiptRegistMapper receiptRegistMapper;
    private final ArReceiptsMapper arReceiptsMapper;
    private final ArReceiptsService arReceiptsService;
    private final ExcclcCanclPopupService excclcCanclPopupService;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 수금 등록 목록 조회
     */
    @Transactional(readOnly = true)
    public List<ReceiptRegistListResponse> selectReceiptRegistList(ReceiptRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return receiptRegistMapper.selectReceiptRegistList(request);
    }

    /**
     * 수금 상세 목록 조회
     */
    @Transactional(readOnly = true)
    public List<ReceiptRegistDetailResponse> selectReceiptDetailList(Long receiptId, String officeId) {
        if (receiptId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        Map<String, Object> params = new HashMap<>();
        params.put("receiptId", receiptId);
        params.put("officeId", officeId);
        return receiptRegistMapper.selectReceiptDetailList(params);
    }

    /**
     * 수금 정보 저장 (헤더 + 상세)
     */
    @Transactional
    public void saveReceipt(ReceiptRegistSaveRequest request) {
        if (request == null || request.getHeader() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String currentUser = getCurrentUser();
        ReceiptRegistHeaderRequest header = request.getHeader();

        // 감사 정보 및 프로그램 정보 설정
        header.setLastUpdatedBy(currentUser);
        header.setProgramId("ReceiptRegist");
        header.setTerminalId("LOCAL");

        // [추가] 필수 필드 자동 보완 (EX_TYPE, ACC_CODE_DR, ACC_CODE_CR, ORG_ID, DVS)
        if (header.getOrgId() == null || header.getOrgId().isEmpty()) {
            header.setOrgId(arReceiptsMapper.selectRspnOffice(header.getOfficeId()));
        }
        if (header.getDvs() == null || header.getDvs().isEmpty()) {
            header.setDvs(header.getReceiptDept());
        }

        // ACC_CODE_DR 및 ACC_CODE_CR 설정 로직 변경 (ONERP_CODES 참조)
        if ((header.getAccCodeDr() == null || header.getAccCodeDr().isEmpty()) ||
                (header.getAccCodeCr() == null || header.getAccCodeCr().isEmpty())) {

            Map<String, Object> params = new HashMap<>();
            params.put("AS_OFFICE_ID", header.getOfficeId());
            params.put("AS_MODULE", "AR");
            params.put("AS_TYPE", "COLTYP");
            params.put("AS_CODE", header.getReceiptType());

            Map<String, Object> accData = arReceiptsMapper.selectOnERPCodesAccData(params);

            if (accData != null) {
                if (header.getAccCodeDr() == null || header.getAccCodeDr().isEmpty()) {
                    header.setAccCodeDr((String) accData.get("ACC_CDE_DR"));
                }
                if (header.getAccCodeCr() == null || header.getAccCodeCr().isEmpty()) {
                    header.setAccCodeCr((String) accData.get("ACC_CDE_CR"));
                }
            }

            // 조회 결과가 없거나 값이 설정되지 않은 경우 Fallback (기존 로직: *DEFAULT)
            if (header.getAccCodeDr() == null || header.getAccCodeDr().isEmpty()) {
                String accCodeDr = arReceiptsMapper.selectAutoAccCde(header.getOfficeId(), "AR", "PAYMENT", "COLTYP",
                        "*DEFAULT");
                header.setAccCodeDr(accCodeDr);
            }
            if (header.getAccCodeCr() == null || header.getAccCodeCr().isEmpty()) {
                header.setAccCodeCr(arReceiptsMapper.selectAutoAccCde(header.getOfficeId(), "AR", "PAYMENT", "UNAPPLY",
                        "*DEFAULT"));
            }
        }

        // EX_TYPE은 프론트에서 넘어온 값을 우선시하지만 없으면 기본값 설정
        if (header.getExType() == null || header.getExType().isEmpty()) {
            header.setExType("User");
        }

        // 1. 헤더 처리
        if ("C".equals(header.getRowStatus())) {
            Long receiptId = receiptRegistMapper.selectReceiptID();
            header.setReceiptId(receiptId);
            header.setCreatedBy(currentUser);
            receiptRegistMapper.insertReceiptHeader(header);
        } else if ("U".equals(header.getRowStatus())) {
            receiptRegistMapper.updateReceiptHeader(header);
        } else if ("D".equals(header.getRowStatus())) {
            // 상세 데이터 삭제 (헤더 삭제 전)
            if (request.getDetailList() != null) {
                for (ReceiptRegistDetailRequest detail : request.getDetailList()) {
                    receiptRegistMapper.deleteReceiptDetail(detail.getApplyId());
                    updateSalesMaster(detail, "D", header.getOfficeId());
                }
            }
            receiptRegistMapper.deleteReceiptHeader(header.getReceiptId());
            return;
        }

        // 2. 상세 처리
        if (request.getDetailList() != null) {
            // [1st Pass] 정산 취소(Unapply) 우선 처리
            // 취소가 성공해야(DB 상태가 Y일 때) 이후 업데이트가 안전함
            for (ReceiptRegistDetailRequest detail : request.getDetailList()) {
                if ("Unapply".equals(detail.getApplyType()) && "C".equals(detail.getRowStatus())) {
                    UnapplyRequest unapplyReq = new UnapplyRequest();
                    unapplyReq.setReceiptId(header.getReceiptId());
                    unapplyReq.setApplyId(detail.getApplyId()); // 원본 Apply ID
                    unapplyReq.setGlDate(detail.getGlDate());
                    unapplyReq.setOfficeId(header.getOfficeId());

                    excclcCanclPopupService.cancelExcclc(unapplyReq);
                }
            }

            // [2nd Pass] 일반 CRUD 처리
            for (ReceiptRegistDetailRequest detail : request.getDetailList()) {
                // Unapply 행은 이미 처리했으므로 건너뜀
                if ("Unapply".equals(detail.getApplyType()) && "C".equals(detail.getRowStatus())) {
                    continue;
                }

                detail.setReceiptId(header.getReceiptId());
                detail.setLastUpdatedBy(currentUser);
                detail.setProgramId("ReceiptRegist");
                detail.setTerminalId("LOCAL");

                if ("C".equals(detail.getRowStatus())) {
                    detail.setCreatedBy(currentUser);
                    receiptRegistMapper.insertReceiptDetail(detail);
                    updateSalesMaster(detail, "I", header.getOfficeId());
                } else if ("U".equals(detail.getRowStatus())) {
                    receiptRegistMapper.updateReceiptDetail(detail);
                    updateSalesMaster(detail, "I", header.getOfficeId()); // 수정 시에도 수금액 업데이트 필요할 수 있음 (로직 확인 필요)
                } else if ("D".equals(detail.getRowStatus())) {
                    receiptRegistMapper.deleteReceiptDetail(detail.getApplyId());
                    updateSalesMaster(detail, "D", header.getOfficeId());
                }
            }
        }
    }

    /**
     * 매출 마스터 수금 정보 업데이트 (채권 정산 로직 시뮬레이션)
     */
    private void updateSalesMaster(ReceiptRegistDetailRequest detail, String type, String officeId) {
        if (detail.getSlsMstId() == null)
            return;

        Map<String, Object> params = new HashMap<>();
        params.put("slsMstId", detail.getSlsMstId());
        params.put("officeId", officeId);

        receiptRegistMapper.updateSaslsmst(params);
    }

    /**
     * 수금 전표 생성 (ArReceiptsService 호출)
     */
    @Transactional
    public Map<String, Object> createReceiptSlip(Long receiptId) {
        return arReceiptsService.createReceiptsSlip(receiptId);
    }

    /**
     * 수금 전표 삭제 (ArReceiptsService 호출)
     */
    @Transactional
    public void deleteReceiptSlip(Long accSlpId) {
        arReceiptsService.deleteReceiptsSlip(accSlpId);
    }

    private String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");
    }

    /**
     * 결재 상신 (Simulation)
     */
    @Transactional
    public void approveReceipt(ReceiptApprovalRequest request) {
        if (request == null || request.getReceiptIdList() == null || request.getReceiptIdList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = getCurrentUser();

        for (Long receiptId : request.getReceiptIdList()) {
            // 1. 헤더 조회
            ReceiptRegistListResponse header = receiptRegistMapper.selectReceiptHeaderById(receiptId);

            if (header == null) {
                throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
            }

            // 2. 결재 상태 체크 (2: 진행중, 3: 완료)
            String status = header.getEdimStatus();
            if ("2".equals(status) || "3".equals(status)) {
                // 이미 결재 진행 중이거나 완료된 경우 예외
                throw new OnerpBizException("이미 결재 진행 중이거나 완료된 수금입니다. ID: " + receiptId);
            }

            // 3. DOC_ID 생성 (시뮬레이션: 수금 ID 사용)
            String docId = header.getDocId();
            if (docId == null || docId.isEmpty()) {
                docId = String.valueOf(receiptId);
            }

            // 4. 결재 정보 업데이트
            Map<String, Object> approvalParams = new HashMap<>();
            approvalParams.put("receiptId", receiptId);
            approvalParams.put("docId", docId);
            approvalParams.put("atchFileId", "");
            approvalParams.put("userId", userId);

            receiptRegistMapper.updateReceiptApproval(approvalParams);

            // 5. 상태 업데이트 (SACOLMST에는 EDIM_STATUS 없으므로 EDIM200T만 업데이트)
            // receiptRegistMapper.updateReceiptStatus(statusParams);

            // 6. 전자결재 상태 테이블(EDIM200T) 동기화
            Map<String, Object> edimParams = new HashMap<>();
            edimParams.put("docId", docId);
            edimParams.put("edimStatus", "3");

            String titleDate = header.getReceiptDate() != null ? header.getReceiptDate() : "";
            if (titleDate.length() == 8) {
                titleDate = titleDate.substring(0, 4) + "-" + titleDate.substring(4, 6) + "-"
                        + titleDate.substring(6, 8);
            }
            edimParams.put("dsTitle",
                    "수금일보 : " + titleDate + "_" + (header.getCustName() != null ? header.getCustName() : ""));

            edimParams.put("userId", userId);

            // 작성자명: 없으면 userId 사용
            String nmWriter = header.getUserName();
            if (nmWriter == null || nmWriter.isEmpty()) {
                nmWriter = userId;
            }
            edimParams.put("nmWriter", nmWriter);

            // 부서코드/명: 없으면 기본값 사용
            String cdDept = header.getReceiptDept();
            if (cdDept == null)
                cdDept = "N/A";
            edimParams.put("cdDept", cdDept);

            String nmDept = header.getUserDeptName();
            if (nmDept == null || nmDept.isEmpty()) {
                nmDept = cdDept;
            }
            edimParams.put("nmDept", nmDept);

            receiptRegistMapper.mergeEdimStatus(edimParams);
        }
    }
}
