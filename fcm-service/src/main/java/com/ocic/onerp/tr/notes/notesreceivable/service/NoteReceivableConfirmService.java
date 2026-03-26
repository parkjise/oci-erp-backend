package com.ocic.onerp.tr.notes.notesreceivable.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmSaveRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmSaveRequest.NoteReceivableConfirmItem;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableHistorySummary;
import com.ocic.onerp.tr.notes.notesreceivable.mapper.NoteReceivableConfirmMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class NoteReceivableConfirmService {

    private final SecurityContextUtils securityContextUtils;
    private final NoteReceivableConfirmMapper noteReceivableConfirmMapper;

    @Transactional(readOnly = true)
    public List<NoteReceivableConfirmResponse> selectNoteConfirmList(NoteReceivableConfirmSearchRequest request) {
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
        request.setAsStatus(isBlank(request.getAsStatus()) ? nvl(request.getAsNoteGb(), "보관") : request.getAsStatus());
        request.setAsPayDate(isBlank(request.getAsPayDate()) ? request.getAsLastStsDt() : request.getAsPayDate());

        return noteReceivableConfirmMapper.selectNoteConfirmList(request);
    }

    @Transactional
    public void saveNoteConfirm(NoteReceivableConfirmSaveRequest request) {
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

        int processedCount = 0;
        for (NoteReceivableConfirmItem item : request.getList()) {
            if (item == null || isBlank(item.getNoteReceivableId())) {
                continue;
            }
            if (!"Y".equalsIgnoreCase(item.getChkFlag())) {
                continue;
            }

            item.setAsOfficeId(request.getAsOfficeId());
            item.setAsRbYn(rbYn);
            item.setAsLastStsDt(request.getAsLastStsDt());
            item.setLastUpdatedBy(currentUser);
            validateRow(item, isProcess);
            if (isProcess) {
                createNoteHistory(item);
            } else {
                rollbackNoteHistory(item);
            }
            processedCount++;
        }

        if (processedCount == 0) {
            throw new OnerpBizException("처리할 데이터를 선택해주세요.");
        }
    }

    private void validateRow(NoteReceivableConfirmItem item, boolean isProcess) {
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

    private void createNoteHistory(NoteReceivableConfirmItem item) {
        Long noteReceivableId = parseLong(item.getNoteReceivableId());
        if (noteReceivableId <= 0L) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        Long nextHistoryId = noteReceivableConfirmMapper.selectNextNoteHistoryId();
        Long maxHistoryNum = toLong(noteReceivableConfirmMapper.selectMaxNoteHistoryNum(noteReceivableId));
        Long nextHistoryNum = maxHistoryNum + 1L;

        item.setNoteHistoryId(nextHistoryId);
        item.setNoteHistoryNum(nextHistoryNum);
        item.setNoteReceivableId(String.valueOf(noteReceivableId));
        item.setNoteStatusNew(nvl(item.getNoteStatusNew(), "보관"));

        if ("보관".equals(item.getNoteStatusNew())) {
            item.setKeepingBank(item.getBnkCdeN());
            item.setBankAcctNbr(item.getBankAcctNbrN());
        }

        noteReceivableConfirmMapper.insertNoteHistory(item);
        syncNoteMasterFromHistory(noteReceivableId, item.getLastUpdatedBy());
    }

    private void rollbackNoteHistory(NoteReceivableConfirmItem item) {
        Long noteReceivableId = parseLong(item.getNoteReceivableId());
        if (noteReceivableId <= 0L) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        Long maxHistoryNum = noteReceivableConfirmMapper.selectMaxNoteHistoryNum(noteReceivableId);
        if (maxHistoryNum == null || maxHistoryNum <= 0L) {
            return;
        }

        Long transId = item.getTransId();
        if (transId != null && transId > 0L) {
            String postYn = nvl(noteReceivableConfirmMapper.selectSlipPostYn(transId), "N");
            if ("Y".equalsIgnoreCase(postYn)) {
                throw new OnerpBizException("해당 회계전표가 전기되었습니다! 전기취소후 취소하세요!");
            }
        }

        int deleted = noteReceivableConfirmMapper.deleteNoteHistory(noteReceivableId, maxHistoryNum);
        if (deleted <= 0) {
            throw new OnerpBizException("받을어음 이력 삭제에 실패했습니다.");
        }
        syncNoteMasterFromHistory(noteReceivableId, item.getLastUpdatedBy());
    }

    private void syncNoteMasterFromHistory(Long noteReceivableId, String lastUpdatedBy) {
        NoteReceivableHistorySummary latest = noteReceivableConfirmMapper.selectLatestHistorySummary(noteReceivableId);
        if (latest == null || latest.getNoteHistoryNum() == null) {
            noteReceivableConfirmMapper.updateMasterToStored(noteReceivableId, nvl(lastUpdatedBy, "SYSTEM"));
            return;
        }

        noteReceivableConfirmMapper.updateMasterFromLatestHistory(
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
