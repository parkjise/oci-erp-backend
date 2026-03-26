/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistMapper.java (fcm-service)
 * 설명        : 수금 등록 매퍼 인터페이스
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistSrchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistHeaderRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistDetailRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptRegistListResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptRegistDetailResponse;

@Mapper
public interface ReceiptRegistMapper {

        /**
         * 수금 ID(SEQ) 조회
         */
        Long selectReceiptID();

        /**
         * 정산 APPLY ID(SEQ) 조회
         */
        Long selectApplyID();

        /**
         * 선수정산 SEQ 조회
         */
        String selectOnacctApplyID();

        /**
         * 가능한 회계일자 조회
         */
        Map<String, Object> selectPossGlDate(Map<String, Object> params);

        /**
         * 수금 등록 목록 조회
         */
        /**
         * 수금 등록 목록 조회
         */
        List<ReceiptRegistListResponse> selectReceiptRegistList(ReceiptRegistSrchRequest request);

        /**
         * 수금 ID로 헤더 단건 조회
         */
        ReceiptRegistListResponse selectReceiptHeaderById(Long receiptId);

        /**
         * 수금 상세 목록 조회
         */
        List<ReceiptRegistDetailResponse> selectReceiptDetailList(Map<String, Object> params);

        /**
         * 수금 헤더 저장
         */
        int insertReceiptHeader(ReceiptRegistHeaderRequest request);

        /**
         * 수금 헤더 수정
         */
        int updateReceiptHeader(ReceiptRegistHeaderRequest request);

        /**
         * 수금 헤더 삭제
         */
        int deleteReceiptHeader(Long receiptId);

        /**
         * 수금 상세 저장
         */
        int insertReceiptDetail(ReceiptRegistDetailRequest request);

        /**
         * 수금 상세 수정
         */
        int updateReceiptDetail(ReceiptRegistDetailRequest request);

        /**
         * 수금 상세 삭제
         */
        int deleteReceiptDetail(Long applyId);

        /**
         * 수금 상세 단건 조회
         */
        ReceiptRegistDetailResponse selectReceiptDetail(Long applyId);

        /**
         * ADJ APPLY_ID 조회
         */
        Long selectApplyIDp(Map<String, Object> params);

        /**
         * Adjustment Unapply 프로시저 호출
         */
        void unapplyADJ(Map<String, Object> params);

        /**
         * 매출 마스터 수금정보 업데이트
         */
        void updateSaslsmst(Map<String, Object> params);

        /**
         * 수금 결재 정보 업데이트
         */
        int updateReceiptApproval(Map<String, Object> params);

        /**
         * 수금 결재 상태 업데이트
         */
        int updateReceiptStatus(Map<String, Object> params);

        /**
         * 전자결재 상태 업데이트 (EDIM200T)
         */
        int mergeEdimStatus(Map<String, Object> params);

}
