package com.ocic.onerp.tr.notes.notesreceivable.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableHistorySummary;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipRegistResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipRegistSaveRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipRegistSaveRequest.NoteReceivableSlipRegistItem;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipRegistSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.mapper.NoteReceivableSlipRegistMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class NoteReceivableSlipRegistService {

    private final SecurityContextUtils securityContextUtils;
    private final NoteReceivableSlipRegistMapper noteReceivableSlipRegistMapper;
    private final CtrNoteRToTrslipService ctrNoteRToTrslipService;

    @Transactional(readOnly = true)
    public List<NoteReceivableSlipRegistResponse> selectNoteSlipRegistList(NoteReceivableSlipRegistSearchRequest request) {
        if (request == null || isBlank(request.getAsOfficeId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        if (isBlank(request.getAsDateMatFr()) || isBlank(request.getAsDateMatTo())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        request.setAsDvs(defaultLike(request.getAsDvs()));
        request.setAsBnkCde(defaultLike(request.getAsBnkCde()));
        request.setAsAcctNbr(defaultLike(request.getAsAcctNbr()));
        request.setAsRbYn(isBlank(request.getAsRbYn()) ? "Y" : request.getAsRbYn());
        request.setAsNoteNum(isBlank(request.getAsNoteNum()) ? "" : request.getAsNoteNum());
        request.setAsCurrency(defaultLike(request.getAsCurrency()));
        request.setAsNoteGb(isBlank(request.getAsNoteGb()) ? "결제" : request.getAsNoteGb());
        request.setAsStatus(isBlank(request.getAsStatus()) ? request.getAsNoteGb() : request.getAsStatus());
        request.setAsPayDate(isBlank(request.getAsPayDate()) ? request.getAsLastStsDt() : request.getAsPayDate());

        return noteReceivableSlipRegistMapper.selectNoteSlipRegistList(request);
    }

    @Transactional
    public void saveNoteSlipRegist(
            NoteReceivableSlipRegistSaveRequest request,
            HttpServletRequest httpServletRequest) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        if (isBlank(request.getAsOfficeId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        final String currentUser = securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");
        final String rbYn = isBlank(request.getAsRbYn()) ? "Y" : request.getAsRbYn();
        final boolean isProcess = "Y".equalsIgnoreCase(rbYn);

        if (isProcess && isBlank(request.getAsLastStsDt())) {
            throw new OnerpBizException("처리일자를 확인하세요.");
        }

        final Set<String> batchTargetStatuses = Set.of("결제", "할인", "부도");

        // 컨트롤러/REST에서 AS-IS의 terminal_id 대체값 세팅
        String terminalId = "127.0.0.1";
        if (httpServletRequest != null) {
            try {
                terminalId = IpUtil.getLocalIp(httpServletRequest);
            } catch (Exception ignore) {
                // fallback
            }
        }

        // 체크된 대상만 추려서 배치ID 생성/삭제 대상 판단
        List<NoteReceivableSlipRegistItem> targetItems = new java.util.ArrayList<>();
        for (NoteReceivableSlipRegistItem item : request.getList()) {
            if (item == null || isBlank(item.getNoteReceivableId())) {
                continue;
            }
            if (!"Y".equalsIgnoreCase(item.getChkFlag())) {
                continue;
            }
            targetItems.add(item);
        }

        if (targetItems.isEmpty()) {
            throw new OnerpBizException("처리할 데이터를 선택해주세요.");
        }

        String programId = "W_TR_AB106E0";
        boolean needBatch = false;
        for (NoteReceivableSlipRegistItem item : targetItems) {
            String statusNew = nvl(item.getNoteStatusNew());
            if ("부도".equals(statusNew)) {
                programId = "W_TR_AB210E0";
            } else if ("반환".equals(statusNew)) {
                programId = "W_TR_AB112E0";
            }
            if (batchTargetStatuses.contains(statusNew)) {
                needBatch = true;
            }
        }

        Long batchId = null;
        if (isProcess && needBatch) {
            batchId = ctrNoteRToTrslipService.selectNextTrBatchId();
        }

        Set<Long> transIdsToDelete = new HashSet<>();
        if (!isProcess) {
            for (NoteReceivableSlipRegistItem item : targetItems) {
                String statusNew = nvl(item.getNoteStatusNew());
                if (batchTargetStatuses.contains(statusNew) && item.getTransId() != null && item.getTransId() > 0L) {
                    transIdsToDelete.add(item.getTransId());
                }
            }
        }

        int processedCount = 0;
        for (NoteReceivableSlipRegistItem item : targetItems) {
            if (item == null || isBlank(item.getNoteReceivableId())) {
                continue;
            }
            if (!"Y".equalsIgnoreCase(item.getChkFlag())) {
                continue;
            }

            item.setAsOfficeId(request.getAsOfficeId());
            item.setAsRbYn(rbYn);
            item.setAsLastStsDt(request.getAsLastStsDt());
            item.setAsNoteGb(request.getAsNoteGb());
            item.setLastUpdatedBy(currentUser);

            // AS-IS: 배치 전표 생성(P_CRT_TRSLIP_BATCH) 대상 이력에 ATTRIBUTE6 = il_batch_id
            String resolvedStatusNew = nvl(item.getNoteStatusNew());
            if (isProcess && batchId != null && batchTargetStatuses.contains(resolvedStatusNew)) {
                item.setAttribute6(batchId);
            }

            validateRow(item, isProcess);
            if (isProcess) {
                createNoteHistory(item);
            } else {
                // AS-IS: 결제/할인/부도 취소는 배치 전표 삭제(P_DEL_TRSLIP_BATCH)로 처리
                if (batchTargetStatuses.contains(resolvedStatusNew)) {
                    // procedure에서 history/master까지 정리하므로 skip
                } else {
                    rollbackNoteHistory(item);
                }
            }
            processedCount++;
        }

        if (processedCount == 0) {
            throw new OnerpBizException("처리할 데이터를 선택해주세요.");
        }

        // AS-IS: 저장 완료 후 결제/할인/부도면 배치 전표 생성 1회 호출
        if (isProcess && batchId != null) {
            com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest trReq =
                    new com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest();
            trReq.setBatchId(batchId);
            trReq.setUserId(currentUser);
            trReq.setProgramId(programId);
            trReq.setTerminalId(terminalId);

            com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest result =
                    ctrNoteRToTrslipService.createNoteBatchTrSlip(trReq);
            if (!"S".equalsIgnoreCase(result.getPResult())) {
                throw new OnerpBizException(result.getPErrbuff());
            }
        }

        // AS-IS: 취소에서 결제/할인/부도면 배치 전표 삭제
        if (!isProcess && !transIdsToDelete.isEmpty()) {
            // 전기 여부 체크(AS-IS의 “전기 완료상태면 삭제불가” 정책 대응)
            for (Long transId : transIdsToDelete) {
                String postYn = nvl(noteReceivableSlipRegistMapper.selectSlipPostYn(transId), "N");
                if ("Y".equalsIgnoreCase(postYn)) {
                    throw new OnerpBizException("해당 회계전표가 전기되었습니다! 전기취소후 취소하세요!");
                }
            }

            for (Long transId : transIdsToDelete) {
                com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest delReq =
                        new com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest();
                delReq.setSlpHeaderId(transId);
                delReq.setUserId(currentUser);
                delReq.setProgramId(programId);
                delReq.setTerminalId(terminalId);

                com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest result =
                        ctrNoteRToTrslipService.deleteNoteBatchTrSlip(delReq);
                if (!"OK".equalsIgnoreCase(result.getPResult())) {
                    throw new OnerpBizException(result.getPErrbuff());
                }
            }
        }
    }

    private void validateRow(NoteReceivableSlipRegistItem item, boolean isProcess) {
        if (!isProcess) {
            return;
        }

        if (toLong(item.getPayAmt()) <= 0L) {
            throw new OnerpBizException("처리금액을 입력해주세요.");
        }

        String status = nvl(item.getNoteStatusNew());
        if ("결제".equals(status)) {
            requireValue(item.getNoteKind(), "어음종류를 선택해주세요.");
            requireValue(item.getKeepingBank(), "보관은행을 선택해주세요.");
            requireValue(item.getBankAcctNbr(), "보관계좌를 선택해주세요.");
            if ("표지".equals(item.getNoteKind())) {
                requireValue(item.getCorpTaxObligor(), "발행은행을 선택해주세요.");
            }
            return;
        }

        if ("보관".equals(status)) {
            if (isBlank(item.getBnkCdeN()) || isBlank(item.getBankAcctNbrN())) {
                throw new OnerpBizException("신위탁은행정보를 입력해주세요.");
            }
            return;
        }

        if ("할인".equals(status)) {
            requireValue(item.getDiscountBank(), "할인은행을 입력해 주세요.");
            if (toDouble(item.getDiscountRate()) <= 0D) {
                throw new OnerpBizException("할인율을 입력해 주세요.");
            }
            if (toLong(item.getDiscountAmount()) <= 0L) {
                throw new OnerpBizException("할인금액을 입력해 주세요.");
            }
            requireValue(item.getDiscountBankAcctNbr(), "할인입금계좌를 입력해 주세요.");
            if (parseLong(item.getDiscountDays()) <= 0L) {
                throw new OnerpBizException("할인일수를 입력해 주세요.");
            }
        }
    }

    private void createNoteHistory(NoteReceivableSlipRegistItem item) {
        Long noteReceivableId = parseLong(item.getNoteReceivableId());
        if (noteReceivableId <= 0L) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        Long nextHistoryId = noteReceivableSlipRegistMapper.selectNextNoteHistoryId();
        Long maxHistoryNum = toLong(noteReceivableSlipRegistMapper.selectMaxNoteHistoryNum(noteReceivableId));
        Long nextHistoryNum = maxHistoryNum + 1L;

        item.setNoteHistoryId(nextHistoryId);
        item.setNoteHistoryNum(nextHistoryNum);
        item.setNoteReceivableId(String.valueOf(noteReceivableId));
        item.setNoteStatusNew(nvl(item.getNoteStatusNew(), "보관"));

        if ("보관".equals(item.getNoteStatusNew())) {
            item.setKeepingBank(item.getBnkCdeN());
            item.setBankAcctNbr(item.getBankAcctNbrN());
        }

        noteReceivableSlipRegistMapper.insertNoteHistory(item);
        syncNoteMasterFromHistory(noteReceivableId, item.getLastUpdatedBy());
    }

    private void rollbackNoteHistory(NoteReceivableSlipRegistItem item) {
        Long noteReceivableId = parseLong(item.getNoteReceivableId());
        if (noteReceivableId <= 0L) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        Long maxHistoryNum = noteReceivableSlipRegistMapper.selectMaxNoteHistoryNum(noteReceivableId);
        if (maxHistoryNum == null || maxHistoryNum <= 0L) {
            return;
        }

        Long transId = item.getTransId();
        if (transId != null && transId > 0L) {
            String postYn = nvl(noteReceivableSlipRegistMapper.selectSlipPostYn(transId), "N");
            if ("Y".equalsIgnoreCase(postYn)) {
                throw new OnerpBizException("해당 회계전표가 전기되었습니다! 전기취소후 취소하세요!");
            }
        }

        // AS-IS(반환 취소): 전표 삭제(P_DEL_TRSLIP) 후 이력 삭제
        if ("반환".equals(nvl(item.getNoteStatusNew())) && transId != null && transId > 0L) {
            if (item.getNoteHistoryId() == null || item.getNoteHistoryId() <= 0L) {
                throw new OnerpBizException("반환 취소를 위한 이력 ID(noteHistoryId)가 없습니다.");
            }
            com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest delReq =
                    new com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest();
            delReq.setNoteHistoryId(item.getNoteHistoryId());
            delReq.setSlpHeaderId(transId);
            // userId/programId/terminalId는 CtrNoteRToTrslipService 쪽 GL_INTERFACE 적재에만 사용.
            // 반환 취소는 전표 삭제만 수행하므로 필수 아님.
            com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest delRes =
                    ctrNoteRToTrslipService.deleteNoteTrSlip(delReq);
            if (!"OK".equalsIgnoreCase(delRes.getPResult())) {
                throw new OnerpBizException(delRes.getPErrbuff());
            }
        }

        int deleted = noteReceivableSlipRegistMapper.deleteNoteHistory(noteReceivableId, maxHistoryNum);
        if (deleted <= 0) {
            throw new OnerpBizException("받을어음 이력 삭제에 실패했습니다.");
        }
        syncNoteMasterFromHistory(noteReceivableId, item.getLastUpdatedBy());
    }

    private void syncNoteMasterFromHistory(Long noteReceivableId, String lastUpdatedBy) {
        NoteReceivableHistorySummary latest = noteReceivableSlipRegistMapper.selectLatestHistorySummary(noteReceivableId);
        if (latest == null || latest.getNoteHistoryNum() == null) {
            noteReceivableSlipRegistMapper.updateMasterToStored(noteReceivableId, nvl(lastUpdatedBy, "SYSTEM"));
            return;
        }

        noteReceivableSlipRegistMapper.updateMasterFromLatestHistory(
                noteReceivableId,
                latest.getNoteHistoryNum(),
                latest.getNoteHistoryDate(),
                latest.getNoteReceivableStatus(),
                toLong(latest.getPayAmtSum()),
                nvl(lastUpdatedBy, "SYSTEM"));
    }

    private String defaultLike(String value) {
        return isBlank(value) ? "%" : value;
    }

    private void requireValue(String value, String message) {
        if (isBlank(value)) {
            throw new OnerpBizException(message);
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String nvl(String value) {
        return value == null ? "" : value;
    }

    private String nvl(String value, String defaultValue) {
        return value == null ? defaultValue : value;
    }

    private Long toLong(Long value) {
        return value == null ? 0L : value;
    }

    private Double toDouble(Double value) {
        return value == null ? 0D : value;
    }

    private Long parseLong(String value) {
        if (isBlank(value)) {
            return 0L;
        }
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException ex) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
    }
}
