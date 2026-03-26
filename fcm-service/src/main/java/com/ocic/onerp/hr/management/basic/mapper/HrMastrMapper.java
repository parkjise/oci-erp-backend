package com.ocic.onerp.hr.management.basic.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.hr.management.basic.dto.request.HrMastrSrchRequest;
import com.ocic.onerp.hr.management.basic.dto.response.HrMastrResponse;

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : HrMastrMapper.java
 * 설명        : 인사마스터 Mapper
 * 변경이력    :
 * - 2026.03.05 : LeeSangChan (최초 작성)
 */
@Mapper
public interface HrMastrMapper {

    /**
     * 인사마스터 목록 조회
     */
    List<HrMastrResponse> selectHrMastrList(HrMastrSrchRequest request);

    /**
     * 인사마스터(인사) 조회
     */
    List<Map<String, Object>> selectHrMastrBasicList(HrMastrSrchRequest request);

    /**
     * 인사마스터(발령) 조회
     */
    List<Map<String, Object>> selectHrMastrOrderList(HrMastrSrchRequest request);

    /**
     * 인사마스터(학력) 조회
     */
    List<Map<String, Object>> selectHrMastrAcdcrList(HrMastrSrchRequest request);

    /**
     * 인사마스터(가족) 조회
     */
    List<Map<String, Object>> selectHrMastrFmllyList(HrMastrSrchRequest request);

    /**
     * 인사마스터(경력) 조회
     */
    List<Map<String, Object>> selectHrMastrCreerList(HrMastrSrchRequest request);

    /**
     * 인사마스터(자격) 조회
     */
    List<Map<String, Object>> selectHrMastrQllcsList(HrMastrSrchRequest request);

    /**
     * 인사마스터(자격 선임) 조회
     */
    List<Map<String, Object>> selectHrMastrQllcsDtlList(HrMastrSrchRequest request);

    /**
     * 인사마스터(상벌) 조회
     */
    List<Map<String, Object>> selectHrMastrPrizeList(HrMastrSrchRequest request);

    /**
     * 인사마스터(교육) 조회
     */
    List<Map<String, Object>> selectHrMastrEdudeList(HrMastrSrchRequest request);

    /**
     * 인사마스터(외국어) 조회
     */
    List<Map<String, Object>> selectHrMastrFrgnlList(HrMastrSrchRequest request);

    /**
     * 인사마스터(평가) 조회
     */
    List<Map<String, Object>> selectHrMastrPersonEvalList(HrMastrSrchRequest request);

    /**
     * 인사마스터(파일) 조회
     */
    List<Map<String, Object>> selectHrMastrHrFileList(HrMastrSrchRequest request);

    /**
     * 인사마스터(기본) - PAPEDTL 수정
     */
    int updateHrMastrBasicPapedtl(Map<String, Object> record);

    /**
     * 인사마스터(기본) - PAADDRS 머지
     */
    int mergeHrMastrBasicPaaddrs(Map<String, Object> record);

    /**
     * 인사마스터(기본) - PAMLTBD 머지
     */
    int mergeHrMastrBasicPamltbd(Map<String, Object> record);

    /**
     * 인사마스터(학력) 저장
     */
    int insertHrMastrAcdcr(Map<String, Object> record);

    int updateHrMastrAcdcr(Map<String, Object> record);

    int deleteHrMastrAcdcr(Map<String, Object> record);

    /**
     * 인사마스터(가족) 저장
     */
    int insertHrMastrFmlly(Map<String, Object> record);

    int updateHrMastrFmlly(Map<String, Object> record);

    int deleteHrMastrFmlly(Map<String, Object> record);

    /**
     * 인사마스터(경력) 저장
     */
    int insertHrMastrCreer(Map<String, Object> record);

    int updateHrMastrCreer(Map<String, Object> record);

    int deleteHrMastrCreer(Map<String, Object> record);

    /**
     * 인사마스터(자격) 시퀀스 조회
     */
    int selectPaqllcsSeq();

    /**
     * 인사마스터(자격) 저장
     */
    int insertHrMastrQllcs(Map<String, Object> record);

    int updateHrMastrQllcs(Map<String, Object> record);

    int deleteHrMastrQllcs(Map<String, Object> record);

    /**
     * 인사마스터(자격 선임) 저장
     */
    int insertHrMastrQllcsDtl(Map<String, Object> record);

    int updateHrMastrQllcsDtl(Map<String, Object> record);

    int deleteHrMastrQllcsDtl(Map<String, Object> record);

    int deleteHrMastrQllcsDtlByParent(Map<String, Object> record);

    /**
     * 인사마스터(상벌) 저장
     */
    int insertHrMastrPrize(Map<String, Object> record);

    int updateHrMastrPrize(Map<String, Object> record);

    int deleteHrMastrPrize(Map<String, Object> record);

    /**
     * 인사마스터(교육) 저장
     */
    int insertHrMastrEdude(Map<String, Object> record);

    int updateHrMastrEdude(Map<String, Object> record);

    int deleteHrMastrEdude(Map<String, Object> record);

    /**
     * 인사마스터(외국어) 저장
     */
    int insertHrMastrFrgnl(Map<String, Object> record);

    int updateHrMastrFrgnl(Map<String, Object> record);

    int deleteHrMastrFrgnl(Map<String, Object> record);

    /**
     * 인사마스터(파일) 저장
     */
    int insertHrMastrHrFile(Map<String, Object> record);

    int updateHrMastrHrFile(Map<String, Object> record);

    int deleteHrMastrHrFile(Map<String, Object> record);

    /**
     * 양력 -> 음력 변환 조회 (구소스 P_INSA_SUNLUN.SQL 참조)
     */
    String selectLunarDate(Map<String, Object> params);

    /**
     * 음력 -> 양력 변환 조회 (구소스 P_INSA_SUNLUN.SQL 참조)
     */
    Map<String, Object> selectSolarDate(Map<String, Object> params);
}
