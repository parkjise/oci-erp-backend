package com.ocic.onerp.tr.notes.notesreceivable.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistLeftResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistRightResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistSaveRequest.DshnrRepayRegistSaveItem;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistSearchRequest;

@Mapper
public interface DshnrRepayRegistMapper {
    List<DshnrRepayRegistLeftResponse> selectLeftList(DshnrRepayRegistSearchRequest request);

    List<DshnrRepayRegistRightResponse> selectRightList(@Param("asNoteReceivableId") Long asNoteReceivableId);

    Long selectNextNoteRepayId();

    int insertRepay(@Param("item") DshnrRepayRegistSaveItem item,
            @Param("officeId") String officeId,
            @Param("noteReceivableId") Long noteReceivableId,
            @Param("currentUser") String currentUser);

    int updateRepay(@Param("item") DshnrRepayRegistSaveItem item,
            @Param("currentUser") String currentUser);

    int deleteRepay(@Param("noteRepayId") Long noteRepayId);

    int updateNoteReceivableStatus(@Param("noteReceivableId") Long noteReceivableId);
}
