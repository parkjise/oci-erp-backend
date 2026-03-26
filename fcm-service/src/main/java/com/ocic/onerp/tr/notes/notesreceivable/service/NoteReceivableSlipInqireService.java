package com.ocic.onerp.tr.notes.notesreceivable.service;

import static java.util.Objects.isNull;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireDetailRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireHistoryResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireListResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireMasterResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.mapper.NoteReceivableSlipInqireMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NoteReceivableSlipInqireService {

    private final NoteReceivableSlipInqireMapper noteReceivableSlipInqireMapper;

    @Transactional(readOnly = true)
    public List<NoteReceivableSlipInqireListResponse> selectNoteSlipInqireList(NoteReceivableSlipInqireSearchRequest request) {
        if (request == null || isBlank(request.getAsOfficeId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        if (isBlank(request.getAsMtdtFr()) || isBlank(request.getAsMtdtTo())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        request.setAsDvs(defaultLike(request.getAsDvs()));
        request.setAsNoteNum(isBlank(request.getAsNoteNum()) ? "" : request.getAsNoteNum());
        request.setAsType(isBlank(request.getAsType()) ? "R" : request.getAsType());
        request.setAsCustno(defaultLike(request.getAsCustno()));
        request.setAsStatus(defaultLike(request.getAsStatus()));
        return noteReceivableSlipInqireMapper.selectNoteSlipInqireList(request);
    }

    @Transactional(readOnly = true)
    public List<NoteReceivableSlipInqireMasterResponse> selectNoteSlipInqireMaster(NoteReceivableSlipInqireDetailRequest request) {
        if (isNull(request.getAsNoteReceivableId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return noteReceivableSlipInqireMapper.selectNoteSlipInqireMaster(request);
    }

    @Transactional(readOnly = true)
    public List<NoteReceivableSlipInqireHistoryResponse> selectNoteSlipInqireHistory(NoteReceivableSlipInqireDetailRequest request) {
        if (isNull(request.getAsNoteReceivableId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return noteReceivableSlipInqireMapper.selectNoteSlipInqireHistory(request);
    }

    private String defaultLike(String value) {
        return isBlank(value) ? "%" : value;
    }

    private boolean isBlank(String value) {
        return isNull(value) || value.trim().isEmpty();
    }
}
