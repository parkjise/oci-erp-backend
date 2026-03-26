/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApInvApprovePkgService.java (fcm-service)
 * 설명        : 지출결의 승인 및 전표 생성 서비스 (AP_INV_APPROVE_PKG 변환)
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.service;

import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseSlipRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseSlipResponse;
import com.ocic.onerp.fcm.ap.expense.mapper.ApInvApprovePkgMapper;
import com.ocic.onerp.fcm.gl.intrfc.mapper.GlInterfaceMapper;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ApInvApprovePkgService {

    private final ApInvApprovePkgMapper apInvApprovePkgMapper;
    private final GlInterfaceMapper glInterfaceMapper;
    private final GlInterfaceService glInterfaceService;

    /**
     * 지출결의 전표 생성 (P_CRT_AP_INV_SLIP 변환)
     * 지출결의 상태를 확인하고, 마감 여부를 체크한 뒤 GL 인터페이스를 통해 전표를 생성한다.
     * 전표 생성 성공 시 지출결의 헤더/상세/부가세 테이블에 전표 정보를 업데이트한다.
     *
     * @param request 전표 생성 요청 DTO (사업장, 작성부서, 일자, 일련번호 등)
     * @return 전표 생성 결과 응답 DTO (결과 메시지, 생성된 전표 헤더 ID 등)
     */
    @Transactional
    public ExpenseSlipResponse createApInvSlip(ExpenseSlipRequest request) {
        ExpenseSlipResponse response = new ExpenseSlipResponse();

        try {
            // 00. 헤더 정보 조회 (Get Header)
            Map<String, Object> header = apInvApprovePkgMapper.selectExpenseHeaderForSlip(
                    request.getOfficeId(), request.getMkDept(), request.getMkDate(), request.getMkSer());

            if (header == null) {
                response.setResult("NOT OK!");
                response.setErrBuff("지출결의 내역이 존재하지 않습니다!!");
                return response;
            }

            // 상태 체크 (check Status)
            BigDecimal serAckSlp = (BigDecimal) header.get("SER_ACK_SLP");
            if (serAckSlp != null && serAckSlp.intValue() != 0) {
                response.setResult("NOT OK!");
                response.setErrBuff("지출결의가 이미 승인처리되었습니다!!");
                return response;
            }

            // 00. 상세 내역의 GL 일자 업데이트 (Update GL Date in Detail)
            Map<String, Object> updateParams = new HashMap<>();
            updateParams.put("officeId", request.getOfficeId());
            updateParams.put("mkDept", request.getMkDept());
            updateParams.put("mkDate", formatDate(request.getMkDate()));
            updateParams.put("mkSer", request.getMkSer());
            updateParams.put("glDate", formatDate(request.getGlDate()));
            updateParams.put("cstPayMthd", request.getCstPayMthd());
            updateParams.put("payHopeDate", formatDate(request.getPayHopeDate()));
            updateParams.put("taxRemark", request.getTaxRemark());

            apInvApprovePkgMapper.updateDetailGlDate(updateParams);
            apInvApprovePkgMapper.updateHeaderBeforeSlip(updateParams);

            // 03. 모듈 마감 체크 (Checking Module Closing)
            String glDateStr = formatDate(request.getGlDate());
            String closingModule = apInvApprovePkgMapper.checkClosingModule(request.getOfficeId(), "AP", glDateStr);
            if ("Y".equals(closingModule)) {
                response.setResult("NOT OK!");
                response.setErrBuff("AP " + glDateStr.substring(0, 4) + "년 " + glDateStr.substring(4, 6)
                        + "월 Period Closing 되었습니다!!");
                return response;
            }

            // 04. 마감 체크 (Checking Closing)
            String closingGl = apInvApprovePkgMapper.checkClosing(request.getOfficeId(), glDateStr);
            if ("Y".equals(closingGl)) {
                response.setResult("NOT OK!");
                response.setErrBuff("GL " + glDateStr.substring(0, 4) + "년 " + glDateStr.substring(4, 6)
                        + "월 Period Closing 되었습니다!!");
                return response;
            }

            // 06. GL 전표 생성 (Import 로직) (Creating GL Slips (Import Logic))
            String jobId = glInterfaceMapper.getNextGlJobId();
            String jobIdStr = "AP" + jobId.substring(2);

            prepareGlInterface(request, jobIdStr);
            GlInterfaceResultResponse importResult = glInterfaceService.importGlInterface(
                    GlInterfaceImportRequest.builder()
                            .jobId(jobIdStr)
                            .delIfTable("N")
                            .commit("N")
                            .build());

            if ("S".equals(importResult.getPResult())) {
                Long slpHeaderId = importResult.getSlpHeaderId();

                // ACPAYCTFH 업데이트를 위해 생성된 전표 정보 조회 (Fetch generated slip info for updating
                // ACPAYCTFH)
                Map<String, Object> slipInfo = apInvApprovePkgMapper.selectSlipHeaderInfo(slpHeaderId);

                Map<String, Object> uptParams = new HashMap<>();
                uptParams.put("mkOfficeId", request.getOfficeId());
                uptParams.put("mkDept", request.getMkDept());
                uptParams.put("mkDate", formatDate(request.getMkDate()));
                uptParams.put("mkSer", request.getMkSer());
                uptParams.put("slpHeaderId", slpHeaderId);

                if (slipInfo != null) {
                    uptParams.put("bltOfficeId", slipInfo.get("BLT_OFFICE_ID"));
                    uptParams.put("bltDeptAckSlp", slipInfo.get("BLT_DEPT_ACK_SLP"));
                    uptParams.put("bltDateAckSlp", formatDate(slipInfo.get("BLT_DATE_ACK_SLP")));
                    uptParams.put("serAckSlp", slipInfo.get("SER_ACK_SLP"));
                }

                apInvApprovePkgMapper.updateHeaderAfterSlip(uptParams);
                apInvApprovePkgMapper.updateDetailAfterSlip(uptParams);
                apInvApprovePkgMapper.updateVatAfterSlip(uptParams);

                response.setResult("OK!");
                response.setSlpHeaderId(slpHeaderId);
            } else {
                response.setResult("NOT OK!");
                response.setErrBuff(importResult.getPErrbuff());
            }

        } catch (Exception e) {
            log.error("Create AP Inv Slip Error", e);
            response.setResult("Error");
            response.setErrBuff(e.getMessage());
        }

        return response;
    }

    /**
     * 지출결의 승인 처리 (P_ONERP_APPROVAL_PKG.ap_approve 변환)
     * 문서 ID로 지출결의 헤더를 조회하고 조건에 맞으면 전표 생성을 수행한다.
     *
     * @param docId 결재 문서 ID
     * @return 지출결의 승인 결과
     */
    @Transactional
    public ExpenseSlipResponse apApprove(Long docId, String userId) {
        ExpenseSlipResponse response = new ExpenseSlipResponse();

        try {
            Map<String, Object> header = apInvApprovePkgMapper.selectExpenseHeaderByDocId(docId);

            if (header != null) {
                Long vDocId = header.get("DOC_ID") != null ? ((Number) header.get("DOC_ID")).longValue() : null;
                String rateType = header.get("EXCHANGE_RATE_TYPE") != null ? header.get("EXCHANGE_RATE_TYPE").toString()
                        : "1";
                String bltOfficeId = header.get("BLT_OFFICE_ID") != null ? header.get("BLT_OFFICE_ID").toString()
                        : null;

                if (vDocId != null && vDocId != 0 && !"미확정".equals(rateType) && bltOfficeId == null) {
                    ExpenseSlipRequest slipRequest = new ExpenseSlipRequest();
                    slipRequest.setOfficeId(header.get("MK_OFFICE_ID").toString());
                    slipRequest.setGlDate(header.get("GL_DATE") != null ? header.get("GL_DATE").toString() : null);
                    slipRequest.setCstPayMthd(
                            header.get("CST_PAY_MTHD") != null ? header.get("CST_PAY_MTHD").toString() : null);
                    slipRequest.setPayHopeDate(
                            header.get("PAY_HOPE_DATE") != null ? header.get("PAY_HOPE_DATE").toString() : null);
                    slipRequest.setMkDept(header.get("MK_DEPT_PAY_CERTF").toString());
                    slipRequest.setMkDate(header.get("MK_DATE_PAY_CERTF").toString());
                    slipRequest.setMkSer(((Number) header.get("SER_PAY_CERTF")).intValue());
                    slipRequest.setTaxRemark(
                            header.get("TAX_REMARK") != null ? header.get("TAX_REMARK").toString() : null);

                    slipRequest.setLang("KOR");
                    slipRequest.setCurrUnit("KRW");
                    slipRequest.setUserId(userId != null ? userId : "SYSTEM");
                    slipRequest.setDocId(docId);

                    ExpenseSlipResponse slipResult = createApInvSlip(slipRequest);

                    log.info("[AP_APPROVE] docId={} result={}", docId, slipResult.getResult());
                    return slipResult;
                }
            }
            response.setResult("S"); // 오라클 프로시저 동일 로직: IF 조건을 안타도 S 반환
            response.setErrBuff("성공");
        } catch (Exception e) {
            log.error("AP Approve Error docId={}", docId, e);
            response.setResult("Error");
            response.setErrBuff(e.getMessage());
        }

        return response;
    }

    /**
     * GL 인터페이스 데이터 준비 및 삽입
     * 지출결의 내역을 조회하여 GL_INTERFACE 테이블에 차변/대변 데이터를 생성한다.
     *
     * @param request 전표 생성 요청 DTO
     * @param jobId   GL 작업 ID
     */
    private void prepareGlInterface(ExpenseSlipRequest request, String jobId) {
        List<Map<String, Object>> details = apInvApprovePkgMapper.selectExpenseDetailsForSlip(
                request.getOfficeId(), request.getMkDept(), request.getMkDate(), request.getMkSer());

        int lineNo = 0;
        for (Map<String, Object> d : details) {
            lineNo++;

            // GL 인터페이스 헤더 정보 설정 (Flattened structure)
            Map<String, Object> gi = new HashMap<>();
            gi.put("jobId", jobId);
            gi.put("status", "N");
            gi.put("userId", request.getUserId());
            gi.put("dateCreated", new Date());

            gi.put("hBltOfficeId", d.get("MK_OFFICE_ID"));
            gi.put("hBltDeptAckSlp", "MSD");
            gi.put("hBltDateAckSlp", formatDate(d.get("GL_DATE")));
            gi.put("hMakeDept", d.get("MK_DEPT_PAY_CERTF"));
            gi.put("hSlipType", "P");
            gi.put("hSlipSrc", "P01");
            gi.put("hOrgId", d.get("ORG_ID"));
            gi.put("hSourceTable", "ACCT.ACPAYCTFH");
            gi.put("hKeyFieldNames", "MK_OFFICE_ID, MK_DEPT_PAY_CERTF, MK_DATE_PAY_CERTF, SER_PAY_CERTF");
            gi.put("hKeyDataType", "VARCHAR2, VARCHAR2, VARCHAR2, NUMBER");
            gi.put("hKeyValue", d.get("MK_OFFICE_ID") + "," + d.get("MK_DEPT_PAY_CERTF") + ","
                    + d.get("MK_DATE_PAY_CERTF") + "," + d.get("SER_PAY_CERTF"));
            gi.put("hReference1",
                    d.get("MK_DEPT_PAY_CERTF") + "," + d.get("MK_DATE_PAY_CERTF") + "," + d.get("SER_PAY_CERTF"));
            gi.put("hReference10", request.getDocId());
            gi.put("hCurrUnit", d.get("CURR_UNIT"));
            gi.put("hDescription", d.get("DESCRIPTION"));

            // GL_INTERFACE는 라인당 하나의 행을 가짐
            // 첫 번째 행: 헤더 정보 + 대변(지급채무)
            // 상세 행: 헤더 정보 + 차변(비용/부가세)

            if (lineNo == 1) {
                // 대변(CR: 지급채무) 데이터 삽입
                Map<String, Object> crGi = new HashMap<>(gi);
                crGi.put("dGlDate", formatDate(d.get("GL_DATE")));
                crGi.put("dDrCrType", "C");
                crGi.put("dCurr", d.get("CURR_UNIT"));
                crGi.put("dAmount", d.get("REQ_AMT"));
                crGi.put("dAmountFr", d.get("CURR_UNIT").equals(request.getCurrUnit()) ? d.get("REQ_AMT")
                        : d.get("CR_FRGN_CURR_AMT"));
                crGi.put("dExchgRate", d.get("CURR_UNIT").equals(request.getCurrUnit()) ? 1 : d.get("CR_EX_RATE"));
                crGi.put("dLineNumber", lineNo);
                crGi.put("dPssnDept", d.get("PSSN_DEPT"));
                crGi.put("dDvs", apInvApprovePkgMapper.getDvsCode(request.getOfficeId(), (String) d.get("PSSN_DEPT")));
                crGi.put("dOrgId", crGi.get("dDvs"));
                crGi.put("dAccMgmtNbr3", d.get("BILL_TO_CUST"));
                crGi.put("dDescription", d.get("DESCRIPTION"));
                crGi.put("dFromSource", "ACCT.ACPAYCTFH");
                crGi.put("dAccountCode", d.get("CR_ACC_CODE"));
                crGi.put("dAccMgmtNbr1Type", "03");
                crGi.put("dAccMgmtNbr1", d.get("BILL_TO_CUST"));
                crGi.put("dAccMgmtNbr2", d.get("MGMT_NBR"));
                crGi.put("dAccMgmtNbr2Type", d.get("MGMT_NBR") != null ? "20" : null);
                crGi.put("mkOfficeId", d.get("MK_OFFICE_ID"));
                crGi.put("mkDeptActCertf", d.get("MK_DEPT_PAY_CERTF"));
                crGi.put("mkDateActCertf", d.get("MK_DATE_PAY_CERTF"));
                crGi.put("serActCertf", d.get("SER_PAY_CERTF"));
                crGi.put("dSourceId", d.get("INVOICE_ID"));

                glInterfaceMapper.insertGlInterface(crGi);
                lineNo++; // 다음 실제 상세를 위해 증가 (Increment for next actual detail)
            }

            // 차변(DR: 비용/부가세) 상세 데이터 설정
            gi.put("dLineNumber", lineNo);
            gi.put("dGlDate", formatDate(d.get("GL_DATE")));
            gi.put("dDrCrType", d.get("DR_CR_TYPE"));
            gi.put("dCurr", d.get("CURR_UNIT"));
            gi.put("dAmount", d.get("OCCUR_AMT"));
            gi.put("dAmountFr",
                    d.get("CURR_UNIT").equals(request.getCurrUnit()) ? d.get("OCCUR_AMT") : d.get("FRGN_CURR_AMT"));
            gi.put("dExchgRate", d.get("CURR_UNIT").equals(request.getCurrUnit()) ? 1 : d.get("DR_EX_RATE"));
            gi.put("dPssnDept", d.get("PSSN_DEPT"));
            gi.put("dDvs", apInvApprovePkgMapper.getDvsCode(request.getOfficeId(), (String) d.get("PSSN_DEPT")));
            gi.put("dOrgId", gi.get("dDvs"));
            gi.put("dAccMgmtNbr3", d.get("BILL_TO_CUST"));
            gi.put("dDescription", d.get("REM"));
            gi.put("dCstCde", d.get("COST_CODE"));
            gi.put("dFromSource", "ACCT.ACPAYCTFD");
            gi.put("dAccountCode", d.get("DR_ACC_CODE") != null ? d.get("DR_ACC_CODE") : d.get("CR_ACC_CODE"));
            gi.put("dAccMgmtNbr1Type", d.get("ACC_MGMT_NBR1_TYPE"));
            gi.put("dAccMgmtNbr1", d.get("ACC_MGMT_NBR1"));
            gi.put("dAccMgmtNbr2Type", d.get("ACC_MGMT_NBR2_TYPE"));
            gi.put("dAccMgmtNbr2", d.get("ACC_MGMT_NBR2"));
            gi.put("mkOfficeId", d.get("MK_OFFICE_ID"));
            gi.put("mkDeptActCertf", d.get("MK_DEPT_PAY_CERTF"));
            gi.put("mkDateActCertf", d.get("MK_DATE_PAY_CERTF"));
            gi.put("serActCertf", d.get("SER_PAY_CERTF"));
            gi.put("seqActCertf", d.get("SEQ_PAY_CERTF"));
            gi.put("dSourceId", d.get("INVOICE_ID"));

            // 기타 필드 (Other fields)
            gi.put("dAccRelAmt", d.get("ACC_REL_AMT"));
            gi.put("dFinGdsGrpCde", d.get("FIN_GDS_GRP_CDE"));
            gi.put("dFinGdsDistType", d.get("ATTRIBUTE2"));
            gi.put("dOccurDate", formatDate(d.get("OCCUR_DATE")));
            gi.put("dMaturDate", formatDate(d.get("MATUR_DATE")));
            gi.put("dTaxType", d.get("TAX_TYPE"));
            gi.put("dVatWthTaxType", d.get("VAT_WTH_TAX_TYPE"));
            gi.put("dQuantity", d.get("INVOICE_QTY"));
            gi.put("dInputSheetId", d.get("INPUT_SHEET_ID"));
            gi.put("dPurkpoId", d.get("PURKPO_ID"));
            gi.put("dProjectCode", d.get("PROJECT_CODE"));
            gi.put("dPoGubun", d.get("PO_GUBUN"));
            gi.put("dChannel1", d.get("CHANNEL1"));
            gi.put("dChannel2", d.get("CHANNEL2"));
            gi.put("dChannel3", d.get("CHANNEL3"));
            gi.put("dItemCode", d.get("ITEM_CODE"));
            gi.put("dItemSegment1", d.get("ITEM_SEGMENT1"));
            gi.put("dItemSegment2", d.get("ITEM_SEGMENT2"));
            gi.put("dItemSegment3", d.get("ITEM_SEGMENT3"));
            gi.put("dFundIcmExpnCde", d.get("FUND_ICM_EXPN_CDE"));
            gi.put("dIntRate", d.get("INT_RATE"));

            glInterfaceMapper.insertGlInterface(gi);
        }
    }

    /**
     * 날짜 객체를 'yyyyMMdd' 형식의 문자열로 변환
     */
    private String formatDate(Object date) {
        if (date == null)
            return null;
        if (date instanceof String) {
            return ((String) date).replaceAll("[^0-9]", "");
        }
        if (date instanceof Date) {
            return new SimpleDateFormat("yyyyMMdd").format((Date) date);
        }
        return date.toString();
    }

    /**
     * 지출결의 승인 전표 삭제 (P_DEL_AP_INV_SLIP 변환)
     * 지출결의 상태를 확인하고, 마감 여부 및 포스팅 여부를 체크한 뒤 GL 전표를 삭제한다.
     * 전표 삭제 성공 시 지출결의 헤더/상세/부가세 테이블의 전표 정보를 초기화한다.
     *
     * @param request 전표 삭제 요청 DTO (사업장, 작성부서, 일자, 일련번호 등)
     * @return 전표 삭제 결과 응답 DTO (결과 메시지 등)
     */
    @Transactional
    public ExpenseSlipResponse deleteApInvSlip(ExpenseSlipRequest request) {
        ExpenseSlipResponse response = new ExpenseSlipResponse();

        try {
            // 01. 지출결의 헤더 조회 (Getting AP Invoice Headers)
            Map<String, Object> header = apInvApprovePkgMapper.selectExpenseHeaderForSlip(
                    request.getOfficeId(), request.getMkDept(), request.getMkDate(), request.getMkSer());

            if (header == null) {
                response.setResult("NOT OK!");
                response.setErrBuff("지출결의 내역이 존재하지 않습니다!!");
                return response;
            }

            String invoiceNo = header.get("INVOICE_NO") != null ? header.get("INVOICE_NO").toString() : "";

            // 02. 지출결의 상태 체크 (Checking AP Invoice Status)
            BigDecimal paidAmount = (BigDecimal) header.get("PAID_AMOUNT");
            if (paidAmount != null && paidAmount.compareTo(BigDecimal.ZERO) != 0) {
                response.setResult("NOT OK!");
                response.setErrBuff(invoiceNo + " 지결이 이미 지급처리되었습니다. 지급취소 후 작업하세요!!");
                return response;
            }

            String payHopeMthd = (String) header.get("PAY_HOPE_MTHD");
            BigDecimal appliedAmount = (BigDecimal) header.get("APPLIED_AMOUNT");
            if ("2".equals(payHopeMthd) && appliedAmount != null && appliedAmount.compareTo(BigDecimal.ZERO) != 0) {
                response.setResult("NOT OK!");
                response.setErrBuff(invoiceNo + " 지결이 이미 선급정산 처리되었습니다. 정산취소 후 작업하세요!!");
                return response;
            }

            // 02. GL 전표 헤더 조회 (Getting GL Slip Headers)
            String bltDeptAckSlp = (String) header.get("BLT_DEPT_ACK_SLP");
            String bltDateAckSlp = formatDate(header.get("BLT_DATE_ACK_SLP"));
            BigDecimal serAckSlp = (BigDecimal) header.get("SER_ACK_SLP");

            if (bltDeptAckSlp == null || bltDateAckSlp == null || serAckSlp == null) {
                response.setResult("NOT OK!");
                response.setErrBuff("GL 전표내역이 존재하지 않습니다!!");
                return response;
            }

            String glSlipNo = bltDeptAckSlp + "-" + bltDateAckSlp + "-" + serAckSlp;

            Map<String, Object> slipHeader = apInvApprovePkgMapper.selectSlipHeaderInfo(
                    header.get("ACC_SLP_ID") != null ? ((BigDecimal) header.get("ACC_SLP_ID")).longValue() : null);

            if (slipHeader == null) {
                response.setResult("NOT OK!");
                response.setErrBuff(glSlipNo + " GL 전표내역이 존재하지 않습니다!!");
                return response;
            }

            Long slpHeaderId = header.get("ACC_SLP_ID") != null
                    ? ((BigDecimal) header.get("ACC_SLP_ID")).longValue()
                    : null;

            // 03. 모듈 마감 체크 (Checking Module Closing)
            String closingModule = apInvApprovePkgMapper.checkClosingModule(
                    request.getOfficeId(), "AP", bltDateAckSlp);
            if ("Y".equals(closingModule)) {
                response.setResult("NOT OK!");
                response.setErrBuff("AP " + bltDateAckSlp.substring(0, 4) + "년 "
                        + bltDateAckSlp.substring(4, 6) + "월 Period Closing 되었습니다!!");
                return response;
            }

            // 04. 마감 체크 (Checking Closing)
            String closingGl = apInvApprovePkgMapper.checkClosing(
                    request.getOfficeId(), formatDate(request.getMkDate()));
            if ("Y".equals(closingGl)) {
                String mkDateStr = formatDate(request.getMkDate());
                response.setResult("NOT OK!");
                response.setErrBuff("GL " + mkDateStr.substring(0, 4) + "년 "
                        + mkDateStr.substring(4, 6) + "월 Period Closing 되었습니다!!");
                return response;
            }

            // 05. 자동 포스팅 여부 체크 (Checking Posting YN)
            String autoPost = apInvApprovePkgMapper.getAutoPostYn(request.getOfficeId(), "P");
            if (autoPost == null) {
                autoPost = "N";
            }

            if ("N".equals(autoPost)) {
                String posted = apInvApprovePkgMapper.getPostYn(slpHeaderId);
                if ("Y".equals(posted)) {
                    response.setResult("NOT OK!");
                    response.setErrBuff(glSlipNo + " 회계전표가 전기되었습니다!");
                    return response;
                }
            }

            // 06. GL 전표 라인 삭제 (Deleting GL Slip Lines)
            apInvApprovePkgMapper.deleteSlipLines(slpHeaderId);

            // 07. GL 전표 헤더 삭제 (Deleting GL Slip Headers)
            apInvApprovePkgMapper.deleteSlipHeader(slpHeaderId);

            // 08. 지출결의 업데이트 (Updating AP Invoice Header)
            Map<String, Object> updateParams = new HashMap<>();
            updateParams.put("mkOfficeId", request.getOfficeId());
            updateParams.put("mkDept", request.getMkDept());
            updateParams.put("mkDate", formatDate(request.getMkDate()));
            updateParams.put("mkSer", request.getMkSer());

            apInvApprovePkgMapper.updateHeaderAfterSlipDelete(updateParams);
            apInvApprovePkgMapper.updateDetailAfterSlipDelete(updateParams);
            apInvApprovePkgMapper.updateVatAfterSlipDelete(updateParams);

            response.setResult("OK!");

        } catch (Exception e) {
            log.error("Delete AP Inv Slip Error", e);
            response.setResult("Error");
            response.setErrBuff(e.getMessage());
        }

        return response;
    }
}
