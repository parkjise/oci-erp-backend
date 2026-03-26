/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistMapper.java (fcm-service)
 * 설명        : ACACKSLPH, ACACKSLPD 테이블 CRUD 및 페이징을 위한 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistConfmRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistSrchRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistDetailRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistHderRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistConfmResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistDetailResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistHderResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistListResponse;

import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistManageItemNmRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistManageItemNmResponse;

@Mapper
@Repository
public interface SlipRegistMapper {

	/**
	 * <pre>
	 * 1. MethodName : selectSlipRegistList
	 * 2. Description: 검색조건에 맞는 전표 등록 목록을 조회합니다.
	 * </pre>
	 * 
	 * @param searchRequest 검색 요청 DTO
	 * @return 전표 등록 목록
	 */
	List<SlipRegistListResponse> selectSlipRegistList(SlipRegistSrchRequest searchRequest);

	/**
	 * <pre>
	 * 1. MethodName : selectSlipSerialNumber
	 * 2. Description: 전표 일련번호를 조회합니다.
	 * </pre>
	 * 
	 * @param searchRequest 요청 DTO
	 * @return 전표 헤더 정보
	 */
	SlipRegistHderResponse selectSlipSerialNumber(SlipRegistSrchRequest searchRequest);

	/**
	 * <pre>
	 * 1. MethodName : createSlipHderId
	 * 2. Description: 전표 헤더 ID를 생성합니다.
	 * </pre>
	 * 
	 * @param searchRequest 요청 DTO
	 * @return 전표 헤더 정보
	 */
	SlipRegistHderResponse createSlipHderId(SlipRegistSrchRequest searchRequest);

	/**
	 * <pre>
	 * 1. MethodName : selectSlipHderId
	 * 2. Description: 전표 헤더 ID를 조회합니다.
	 * </pre>
	 * 
	 * @param searchRequest 요청 DTO
	 * @return 전표 헤더 정보
	 */
	SlipRegistHderResponse selectSlipHderId(SlipRegistSrchRequest searchRequest);

	/**
	 * <pre>
	 * 1. MethodName : selectSlipHderList
	 * 2. Description: 전표 헤더 목록을 조회합니다.
	 * </pre>
	 * 
	 * @param searchRequest 요청 DTO
	 * @return 전표 헤더 정보
	 */
	SlipRegistHderResponse selectSlipHderList(SlipRegistSrchRequest searchRequest);

	/**
	 * <pre>
	 * 1. MethodName : selectSlipDetailList
	 * 2. Description: 전표 상세 목록을 조회합니다.
	 * </pre>
	 * 
	 * @param searchRequest 요청 DTO
	 * @return 전표 상세 목록
	 */
	List<SlipRegistDetailResponse> selectSlipDetailList(SlipRegistSrchRequest searchRequest);

	/**
	 * <pre>
	 * 1. MethodName : insertHeader
	 * 2. Description: 전표 헤더를 등록합니다.
	 * </pre>
	 * 
	 * @param slipHderRequest 요청 DTO
	 */
	void insertHeader(SlipRegistHderRequest slipHderRequest);

	/**
	 * <pre>
	 * 1. MethodName : updateHeader
	 * 2. Description: 전표 헤더를 수정합니다.
	 * </pre>
	 * 
	 * @param slipHderRequest 요청 DTO
	 */
	void updateHeader(SlipRegistHderRequest slipHderRequest);

	/**
	 * <pre>
	 * 1. MethodName : deleteHeader
	 * 2. Description: 전표 헤더를 삭제합니다.
	 * </pre>
	 * 
	 * @param slipHderRequest 요청 DTO
	 */
	void deleteHeader(SlipRegistHderRequest slipHderRequest);

	/**
	 * <pre>
	 * 1. MethodName : insertDetail
	 * 2. Description: 전표 상세를 등록합니다.
	 * </pre>
	 * 
	 * @param slipDetailRequest 요청 DTO
	 */
	void insertDetail(SlipRegistDetailRequest slipDetailRequest);

	/**
	 * <pre>
	 * 1. MethodName : updateDetail
	 * 2. Description: 전표 상세를 수정합니다.
	 * </pre>
	 * 
	 * @param slipDetailRequest 요청 DTO
	 */
	void updateDetail(SlipRegistDetailRequest slipDetailRequest);

	/**
	 * <pre>
	 * 1. MethodName : deleteDetail
	 * 2. Description: 전표 상세를 삭제합니다.
	 * </pre>
	 * 
	 * @param slipDetailRequest 요청 DTO
	 */
	void deleteDetail(SlipRegistDetailRequest slipDetailRequest);

	/**
	 * <pre>
	 * 1. MethodName : selectConfmList
	 * 2. Description: 승인 목록을 조회합니다.
	 * </pre>
	 * 
	 * @param confmRequest 요청 DTO
	 * @return 승인 목록
	 */
	List<SlipRegistConfmResponse> selectConfmList(SlipRegistConfmRequest confmRequest);

	/**
	 * <pre>
	 * 1. MethodName : cancelConfm
	 * 2. Description: 승인을 취소합니다.
	 * </pre>
	 * 
	 * @param confmRequest 요청 DTO
	 */
	void cancelConfm(SlipRegistConfmRequest confmRequest);

	/**
	 * <pre>
	 * 1. MethodName : resetSlipDocId
	 * 2. Description: 승인 취소 시 전표의 문서 ID를 초기화합니다.
	 * </pre>
	 * 
	 * @param confmRequest 요청 DTO
	 */
	void resetSlipDocId(SlipRegistConfmRequest confmRequest);

	/**
	 * <pre>
	 * 1. MethodName : approveConfm
	 * 2. Description: 결재를 상신합니다.
	 * </pre>
	 * 
	 * @param confmRequest 요청 DTO
	 */
	void approveConfm(SlipRegistConfmRequest confmRequest);

	/**
	 * <pre>
	 * 1. MethodName : updateSlipStatus
	 * 2. Description: 전표 상태를 업데이트합니다. (ACACKSLPH)
	 * </pre>
	 * 
	 * @param confmRequest 요청 DTO
	 */
	void updateSlipStatus(SlipRegistConfmRequest confmRequest);

	/**
	 * <pre>
	 * 1. MethodName : selectManageItemNm
	 * 2. Description: 관리항목명을 조회합니다.
	 * </pre>
	 * 
	 * @param request 요청 DTO
	 * @return 관리항목명 정보
	 */
	SlipRegistManageItemNmResponse selectManageItemNm(SlipRegistManageItemNmRequest request);

	/**
	 * <pre>
	 * 1. MethodName : countApprovedApprovers
	 * 2. Description: 결재 진행 상태(승인된 결재자 수)를 카운트합니다.
	 * </pre>
	 * 
	 * @param docId 문서 ID
	 * @return 승인된 결재자 수
	 */
	int countApprovedApprovers(String docId);
}
