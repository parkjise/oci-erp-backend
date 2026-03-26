/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EtcCodeRegistMapper.java
 * 설명        : 기타코드등록 MyBatis Mapper
 * 변경이력    :
 * - 2026.01.21 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.EtcCodeRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.EtcCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.EtcCodeRegistListResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EtcCodeRegistMapper {

    /** 목록 조회 */
    List<EtcCodeRegistListResponse> selectEtcCodeRegistList(EtcCodeRegistSrchRequest request);

    /** 신규 */
    int insertEtcCodeRegist(EtcCodeRegistData data);

    /** 수정 */
    int updateEtcCodeRegist(EtcCodeRegistData data);

    /** 삭제 */
    int deleteEtcCodeRegist(EtcCodeRegistData data);
}
