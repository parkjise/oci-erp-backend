/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LabelMapper.java (system-service)
 * 설명        : 다국어 라벨 및 메시지 조회를 위한 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (LanguageMapper에서 LabelMapper로 변경)
 */
package com.ocic.onerp.system.pgm.lang.label.mapper;

import com.ocic.onerp.system.pgm.lang.label.dto.LabelDto;
import com.ocic.onerp.system.pgm.lang.label.dto.request.LabelSearchRequest;
import com.ocic.onerp.system.pgm.lang.message.dto.MessageDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LabelMapper {

  // ========== 조회 ==========
  /**
   * 모든 언어의 라벨 데이터를 조회합니다.
   * 
   * @return 모든 언어 라벨 목록
   */
  List<LabelDto> findAllLabels();

  /**
   * 검색 조건에 따른 다국어 라벨 목록 조회
   */
  List<LabelDto> selectLabelList(LabelSearchRequest request);

  /**
   * 다국어 라벨 상세 조회
   */
  LabelDto selectLabelByKey(@Param("locable") String locable, @Param("lKey") String lKey);

  /**
   * 모든 언어의 메시지 데이터를 조회합니다.
   *
   * @return 모든 언어 메시지 목록
   */
  List<MessageDto> findAllMessages();

  // ========== CRUD ==========
  /**
   * 다국어 라벨 등록
   */
  int insertLabel(LabelDto labelDto);

  /**
   * 다국어 라벨 수정
   */
  int updateLabel(LabelDto labelDto);

  /**
   * 다국어 라벨 삭제
   */
  int deleteLabel(@Param("locable") String locable, @Param("lKey") String lKey);
}

