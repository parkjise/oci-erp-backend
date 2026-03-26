package com.ocic.onerp.tr.notes.notesreceivable.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmSaveRequest.NoteReceivableConfirmItem;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableHistorySummary;

@Mapper
public interface NoteReceivableConfirmMapper {
    List<NoteReceivableConfirmResponse> selectNoteConfirmList(NoteReceivableConfirmSearchRequest request);

    Long selectNextNoteHistoryId();

    Long selectMaxNoteHistoryNum(@Param("noteReceivableId") Long noteReceivableId);

    String selectSlipPostYn(@Param("transId") Long transId);

    void insertNoteHistory(NoteReceivableConfirmItem item);

    int deleteNoteHistory(@Param("noteReceivableId") Long noteReceivableId, @Param("noteHistoryNum") Long noteHistoryNum);

    NoteReceivableHistorySummary selectLatestHistorySummary(@Param("noteReceivableId") Long noteReceivableId);

    void updateMasterFromLatestHistory(
            @Param("noteReceivableId") Long noteReceivableId,
            @Param("noteHistoryNum") Long noteHistoryNum,
            @Param("noteHistoryDate") String noteHistoryDate,
            @Param("noteReceivableStatus") String noteReceivableStatus,
            @Param("payAmtSum") Long payAmtSum,
            @Param("lastUpdatedBy") String lastUpdatedBy);

    void updateMasterToStored(@Param("noteReceivableId") Long noteReceivableId, @Param("lastUpdatedBy") String lastUpdatedBy);
}
