package com.ocic.onerp.appr.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

import com.ocic.onerp.appr.dto.AppMcfCodeDto;

@Mapper
public interface AppMcfCodeMapper {

    /**
     * 전체 트리 목록을 평면(Flat)으로 가져온다 (서비스에서 자바단 트리 빌드용)
     */
    List<AppMcfCodeDto> selectMcfCodeAll();

    /**
     * 특정 부모 코드의 자식 목록 조회
     */
    List<AppMcfCodeDto> selectMcfCodeListByParent(@Param("parentCode") String parentCode);

    /**
     * 코드 단건 조회
     */
    AppMcfCodeDto selectMcfCode(@Param("mcfCode") String mcfCode);

    /**
     * 새로운 신규 코드 번호를 채번한다 (예: MAX(MCF_CODE) + 1 등. 문자열 '00000172' 포맷)
     */
    String generateNextMcfCode();

    /**
     * 양식 코드 등록
     */
    void insertMcfCode(AppMcfCodeDto mcfCodeDto);

    /**
     * 양식 코드 수정
     */
    int updateMcfCode(AppMcfCodeDto mcfCodeDto);

    /**
     * 양식 코드 삭제
     */
    int deleteMcfCode(@Param("mcfCode") String mcfCode);
    
    /**
     * 해당 코드를 부모로 가지는 자식 노드의 개수를 센다. (하위 노드가 있으면 삭제 방어)
     */
    int countChildren(@Param("mcfCode") String mcfCode);
}
