package com.ocic.onerp.tr.notes.notesreceivable.mapper;

import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireDetailRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireHistoryResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireListResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireMasterResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireSearchRequest;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NoteReceivableSlipInqireMapper {
    List<NoteReceivableSlipInqireListResponse> selectNoteSlipInqireList(NoteReceivableSlipInqireSearchRequest request);

    List<NoteReceivableSlipInqireMasterResponse> selectNoteSlipInqireMaster(NoteReceivableSlipInqireDetailRequest request);

    List<NoteReceivableSlipInqireHistoryResponse> selectNoteSlipInqireHistory(NoteReceivableSlipInqireDetailRequest request);
}
