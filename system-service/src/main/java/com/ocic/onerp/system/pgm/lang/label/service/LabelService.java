/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LabelService.java (system-service)
 * 설명        : 다국어 라벨 및 메시지 조회 서비스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (LanguageService에서 LabelService로 변경)
 */
package com.ocic.onerp.system.pgm.lang.label.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.pgm.lang.label.dto.LabelDto;
import com.ocic.onerp.system.pgm.lang.label.dto.request.LabelSearchRequest;
import com.ocic.onerp.system.pgm.lang.label.dto.request.LabelSaveRequest;
import com.ocic.onerp.system.pgm.lang.label.mapper.LabelMapper;
import com.ocic.onerp.system.pgm.lang.message.dto.MessageDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 다국어 라벨 및 메시지 조회 서비스
 * Frontend 배포 시 translation.json 파일 생성을 위한 데이터를 제공합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LabelService {

  private final LabelMapper labelMapper;

  // ========== 다국어 라벨 조회 ==========
  /**
   * 검색 조건에 따른 다국어 라벨 목록 조회
   */
  @Transactional(readOnly = true)
  public List<LabelDto> selectLabelList(LabelSearchRequest request) {
    return labelMapper.selectLabelList(request);
  }

  /**
   * 다국어 라벨 상세 조회
   */
  @Transactional(readOnly = true)
  public LabelDto selectLabelByKey(String locable, String lKey) {
    LabelDto label = labelMapper.selectLabelByKey(locable, lKey);
    if (label == null) {
      throw new OnerpBizException("MSG_SY_0116");
    }
    return label;
  }

  // ========== 다국어 라벨 저장 ==========
  /**
   * 다국어 라벨 저장 (추가/수정/삭제)
   */
  @Transactional
  public SaveResponse saveLabel(LabelSaveRequest request) {
    int insertCount = 0;
    int updateCount = 0;
    int deleteCount = 0;

    if (request.getLabels() == null || request.getLabels().isEmpty()) {
      return SaveResponse.builder()
          .result("S")
          .insertCount(0)
          .updateCount(0)
          .deleteCount(0)
          .message("저장할 데이터가 없습니다.")
          .build();
    }

    for (LabelSaveRequest.LabelItem item : request.getLabels()) {
      String rowStatus = item.getRowStatus();
      
      if ("C".equals(rowStatus)) {
        // 추가 (감사 필드는 인터셉터에서 자동 설정)
        // 중복 체크
        LabelDto existing = labelMapper.selectLabelByKey(item.getLocable(), item.getLKey());
        if (existing != null) {
          throw new OnerpBizException("MSG_SY_0112", item.getLocable(), item.getLKey());
        }
        
        LabelDto labelDto = LabelDto.builder()
            .locale(item.getLocable())
            .key(item.getLKey())
            .label(item.getLable())
            .desc(item.getLableDesc())
            .build();
        insertCount += labelMapper.insertLabel(labelDto);
      } else if ("U".equals(rowStatus)) {
        // 수정 (감사 필드는 인터셉터에서 자동 설정)
        // oriLocable과 oriLKey가 없으면 현재 값으로 대체 (키 변경이 없는 경우)
        String oriLocable = item.getOriLocable() != null && !item.getOriLocable().trim().isEmpty()
            ? item.getOriLocable()
            : item.getLocable();
        String oriLKey = item.getOriLKey() != null && !item.getOriLKey().trim().isEmpty()
            ? item.getOriLKey()
            : item.getLKey();
        
        LabelDto labelDto = LabelDto.builder()
            .locale(item.getLocable())
            .key(item.getLKey())
            .label(item.getLable())
            .desc(item.getLableDesc())
            .oriLocable(oriLocable)
            .oriLKey(oriLKey)
            .build();
        int updated = labelMapper.updateLabel(labelDto);
        if (updated == 0) {
          log.warn("업데이트할 라벨을 찾을 수 없습니다. locale: {}, key: {}, oriLocale: {}, oriKey: {}", 
              item.getLocable(), item.getLKey(), oriLocable, oriLKey);
        }
        updateCount += updated;
      } else if ("D".equals(rowStatus)) {
        // 삭제
        // lKey 또는 locable이 없으면 DB에는 아직 존재하지 않는 데이터이므로 물리 삭제를 수행하지 않는다.
        String lKey = item.getLKey();
        String locable = item.getLocable();
        
        if (lKey != null && !lKey.trim().isEmpty() 
            && locable != null && !locable.trim().isEmpty()) {
          deleteCount += labelMapper.deleteLabel(locable, lKey);
        }
      }
    }

    return SaveResponse.builder()
        .result("S")
        .insertCount(insertCount)
        .updateCount(updateCount)
        .deleteCount(deleteCount)
        .message("저장 성공")
        .build();
  }

  // ========== 다국어 조회 (Frontend용) ==========
  /**
   * 모든 언어의 라벨과 메시지를 조회하여 Frontend에서 사용할 수 있는 형식으로 변환합니다.
   * 
   * @return 언어별로 그룹화된 라벨과 메시지 맵
   */
  @Transactional(readOnly = true)
  public Map<String, Map<String, Object>> getAllTranslations() {
    List<LabelDto> labels = labelMapper.findAllLabels();
    List<MessageDto> messages = labelMapper.findAllMessages();
    Map<String, Map<String, Object>> translations = new HashMap<>();

    for (LabelDto label : labels) {
      // LOCABLE이 null이거나 비어있으면 건너뛰기
      if (label.getLocale() == null || label.getLocale().trim().isEmpty()) {
        continue;
      }
      
      String locale = label.getLocale().toLowerCase().trim();
      // TODO: 하드코딩된 언어 코드를 코드 테이블이나 설정으로 관리하도록 개선 필요
      if (!locale.equals("ko") && !locale.equals("en")) {
        continue;
      }
      
      translations.putIfAbsent(locale, new HashMap<>());
      // 기존 라벨 값 저장 (기존 코드 호환성 유지)
      setNestedValue(translations.get(locale), label.getKey(), label.getLabel());
      // desc 값이 있으면 별도 키로 저장 (기존 코드에 영향 없음)
      if (label.getDesc() != null && !label.getDesc().isEmpty()) {
        setNestedValue(translations.get(locale), label.getKey() + "_desc", label.getDesc());
      }
    }

    for (MessageDto message : messages) {
      // LANG이 null이거나 비어있으면 건너뛰기
      if (message.getLang() == null || message.getLang().trim().isEmpty()) {
        continue;
      }
      
      String lang = message.getLang().toLowerCase().trim();
      // TODO: 하드코딩된 언어 코드를 코드 테이블이나 설정으로 관리하도록 개선 필요
      if (!lang.equals("ko") && !lang.equals("en")) {
        continue;
      }
      
      translations.putIfAbsent(lang, new HashMap<>());
      setNestedValue(translations.get(lang), message.getMsgKey(), message.getMsgContents());
    }

    return translations;
  }

  /**
   * 점(.)으로 구분된 키를 중첩된 객체 구조로 변환합니다.
   * null 값이면 키를 그대로 사용합니다.
   * 예: "menu.login" -> obj.menu.login = value
   */
  @SuppressWarnings("unchecked")
  private void setNestedValue(Map<String, Object> obj, String path, String value) {
    if (path == null || path.isEmpty()) {
      return;
    }

    // null 값이면 키를 그대로 사용
    String finalValue = (value == null || value.isEmpty()) ? path : value;

    String[] keys = path.split("\\.");
    Map<String, Object> current = obj;

    for (int i = 0; i < keys.length - 1; i++) {
      String key = keys[i];
      current.putIfAbsent(key, new HashMap<String, Object>());
      current = (Map<String, Object>) current.get(key);
    }

    current.put(keys[keys.length - 1], finalValue);
  }
}

