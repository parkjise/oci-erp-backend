/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocBoxMapper.java (appr-service)
 * 설명        : 결재 문서함 관리 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.appr.dto.AppDocBoxDto;
import com.ocic.onerp.appr.dto.AppDocBoxUserDto;

@Mapper
public interface AppDocBoxMapper {
    // 조회
    List<AppDocBoxDto> selectAppDocBoxList(AppDocBoxDto param);

    AppDocBoxDto selectAppDocBoxDetail(Long docBoxId);

    // DML
    int insertAppDocBox(AppDocBoxDto appDocBox);

    int updateAppDocBox(AppDocBoxDto appDocBox);

    int deleteAppDocBox(Long docBoxId);

    // DocBox Users
    List<AppDocBoxUserDto> selectAppDocBoxUserList(Long docBoxId);

    int insertAppDocBoxUser(AppDocBoxUserDto param);

    int deleteAppDocBoxUsers(Long docBoxId);
}
