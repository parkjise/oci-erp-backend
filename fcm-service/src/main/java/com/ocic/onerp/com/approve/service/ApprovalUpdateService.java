/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalUpdateService.java (fcm-service)
 * 설명        : saveEdim 후 업무 테이블 DOC_ID/EAT_KEY 동적 반영 (공통)
 * 변경이력    :
 * - 2025.02.05 : 동적 쿼리 공통 처리용 추가
 */
package com.ocic.onerp.com.approve.service;

import java.util.Map;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.ocic.onerp.com.approve.ApprovalValidator;
import com.ocic.onerp.common.dto.integration.ApprovalUpdateRequest;
import com.ocic.onerp.common.exception.OnerpBizException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * saveEdim 완료 후 업무 테이블(AS_TABLE)에 DOC_ID, EAT_KEY 반영.
 * AS_SET 미사용. AS_SET_DOC_ID / AS_SET_EAT_KEY 컬럼명으로 named parameter 바인딩.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalUpdateService {

    private static final String PARAM_DOC_ID = "docIdValue";
    private static final String PARAM_EAT_KEY = "eatKeyValue";
    private static final String PARAM_KEY_VALUE = "keyValue";

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    /**
     * 업무 테이블에 DOC_ID, EAT_KEY 반영 (AS_SET 미사용. AS_SET_DOC_ID, AS_SET_EAT_KEY 필수)
     *
     * @param request 공통 요청 (docId, asEatKey, asTable, asSetDocIdColumn, asSetEatKeyColumn, asTableKeyValue)
     * @return 반영된 행 수
     */
    @Transactional(rollbackFor = Exception.class)
    public int linkDocId(ApprovalUpdateRequest request) {
        if (!StringUtils.hasText(request.getAsSetDocIdColumn()) || !StringUtils.hasText(request.getAsSetEatKeyColumn())) {
            throw new OnerpBizException("승인 연동: AS_SET_DOC_ID, AS_SET_EAT_KEY는 필수입니다.");
        }
        String tableName = ApprovalValidator.validateIdentifier(request.getAsTable(), "테이블명");
        String keyColumn = ApprovalValidator.validateIdentifier(request.getAsTableKey(), "키 컬럼명");
        String docId = ApprovalValidator.validateIdentifier(request.getDocId().trim(), "DOC_ID");
        String[] keyValues = ApprovalValidator.validateIdentifier(request.getAsTableKeyValue().trim(), "키 컬럼 값").split(",");

        String docIdCol = ApprovalValidator.validateIdentifier(request.getAsSetDocIdColumn().trim(), "DOC_ID 컬럼명");
        String eatKeyCol = ApprovalValidator.validateIdentifier(request.getAsSetEatKeyColumn().trim(), "EAT_KEY 컬럼명");
        String setClause = docIdCol + " = :" + PARAM_DOC_ID + ", " + eatKeyCol + " = :" + PARAM_EAT_KEY;
        String sql = String.format("UPDATE %s SET %s WHERE %s = :" + PARAM_KEY_VALUE, tableName, setClause, keyColumn);

        int updated = 0;
        for (String kv : keyValues) {
            String trimmed = kv != null ? kv.trim() : "";
            if (!StringUtils.hasText(trimmed)) continue;
            String eatKey = StringUtils.hasText(request.getAsEatKey()) ? request.getAsEatKey().trim() : trimmed;
            Map<String, Object> params = Map.of(
                    PARAM_DOC_ID, docId,
                    PARAM_EAT_KEY, eatKey,
                    PARAM_KEY_VALUE, trimmed);
            updated += namedParameterJdbcTemplate.update(sql, new MapSqlParameterSource(params));
        }

        if (updated <= 0) {
            throw new OnerpBizException("결재 링크 반영 실패: 대상 행이 없습니다. table=" + tableName);
        }
        log.info("결재 링크 반영 완료: table={}, keyCount={}, docId={}, updated={}", tableName, keyValues.length, docId, updated);
        return updated;
    }
}
