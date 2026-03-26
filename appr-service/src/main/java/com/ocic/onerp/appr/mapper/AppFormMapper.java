/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppFormMapper.java (appr-service)
 * 설명        : 결재 양식 관리 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.appr.dto.AppFormDto;

@Mapper
public interface AppFormMapper {
    // 조회
    List<AppFormDto> selectAppFormList(AppFormDto param);

    AppFormDto selectAppFormDetail(Long formId);

    // DML
    int insertAppForm(AppFormDto appForm);

    int updateAppForm(AppFormDto appForm);

    int deleteAppForm(Long formId);

    // 수신결재자
    List<com.ocic.onerp.appr.dto.AppFormReceiverDto> selectAppFormReceiverList(Long formId);

    int insertAppFormReceivers(List<com.ocic.onerp.appr.dto.AppFormReceiverDto> list);

    int deleteAppFormReceivers(Long formId);
}
