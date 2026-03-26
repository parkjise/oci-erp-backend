package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.CorpCardRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.CorpCardRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.CorpCardRegistListResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 법인카드 등록 MyBatis Mapper
 *
 * - 법인카드 목록 조회
 * - 법인카드 중복 체크
 * - 법인카드 생성 / 수정 / 삭제
 */
@Mapper
@Repository
public interface CorpCardRegistMapper {

    /**
     * 법인카드 등록 목록 조회
     *
     * @param request 법인카드 검색 조건 DTO
     * @return 법인카드 목록
     */
    List<CorpCardRegistListResponse> selectCorpCardList(CorpCardRegistSrchRequest request);

    /**
     * 법인카드 중복 체크
     *
     * - 사무소ID + 카드번호 기준 중복 여부 확인
     *
     * @param request 법인카드 검색 조건 DTO
     * @return 중복 건수
     */
    int checkDuplication(CorpCardRegistSrchRequest request);

    /**
     * 법인카드 신규 등록
     *
     * @param data 법인카드 등록 데이터
     */
    void insertCorpCard(CorpCardRegistData data);

    /**
     * 법인카드 수정
     *
     * @param data 법인카드 수정 데이터
     */
    void updateCorpCard(CorpCardRegistData data);

    /**
     * 법인카드 삭제
     *
     * @param data 법인카드 삭제 데이터
     */
    void deleteCorpCard(CorpCardRegistData data);
}
