/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppApprovalLineMapper.java (appr-service)
 * 설명        : 즐겨찾기 결재선 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.appr.dto.AppApprovalLineDto;
import com.ocic.onerp.appr.dto.AppApprovalLineUserDto;

@Mapper
public interface AppApprovalLineMapper {

    // Master
    List<AppApprovalLineDto> selectApprovalLineList(AppApprovalLineDto param);

    AppApprovalLineDto selectApprovalLineDetail(Long lineId);

    int insertApprovalLine(AppApprovalLineDto param);

    int updateApprovalLine(AppApprovalLineDto param);

    int updateApprovalLineName(AppApprovalLineDto param);

    int deleteApprovalLine(Long lineId);

    // Detail (Users)
    List<AppApprovalLineUserDto> selectApprovalLineUserList(AppApprovalLineUserDto param);

    int insertApprovalLineUser(AppApprovalLineUserDto param);

    int deleteApprovalLineUsers(Long lineId);
}
