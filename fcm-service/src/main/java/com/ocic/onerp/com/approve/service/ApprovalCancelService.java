/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalCancelService.java (fcm-service)
 * 설명        : 승인 취소 공통 서비스 - 여러 도메인 공통
 * 변경이력    :
 * - 2025.02.05 : 로직 이전 공통화
 */
package com.ocic.onerp.com.approve.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.ocic.onerp.com.approve.ApprovalValidator;
import com.ocic.onerp.common.dto.integration.ApprovalCancelRequest;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.service.integration.ApprIntegrationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 승인 취소 공통 서비스.
 * 여러 도메인(전표, 지출결의 등)에서 공통 사용.
 * 테이블명·컬럼명은 식별자 패턴 검증 후 동적으로 사용.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalCancelService {

    private static final String DEFAULT_OFFICE = "OSE";

    private final JdbcTemplate jdbcTemplate;
    private final ApprIntegrationService apprIntegrationService;

    /**
     * 승인 취소 - 공통 처리
     *
     * @param request 승인 취소 요청 (asTable, asWhereValue, docId, office)
     */
    @Transactional(rollbackFor = Exception.class)
    public void cancelApproval(ApprovalCancelRequest request) {

        String tableName  = ApprovalValidator.validateIdentifier(request.getAsTable(), "테이블명");
        String keyColumn  = ApprovalValidator.validateIdentifier(request.getAsWhereColumn(), "키 컬럼명");
        String docId = ApprovalValidator.validateIdentifier(request.getDocId().trim(), "DOC_ID");
        String keyValue = ApprovalValidator.validateIdentifier(request.getAsWhereValue().trim(), "키 컬럼 값");

        if (countApprovedApprovers(docId) > 0) {
            throw new OnerpBizException("이미 결재 승인 처리된 내역이 있어 취소할 수 없습니다.");
        }

        String office = StringUtils.hasText(request.getOffice())
                      ? request.getOffice().trim() : DEFAULT_OFFICE;
        apprIntegrationService.cancelApproval(docId, office);

        String sql = String.format(
            "UPDATE %s SET DOC_ID = NULL WHERE %s = ?",
            tableName, keyColumn
        );
        int updated = jdbcTemplate.update(sql, keyValue);

        log.info("승인 취소 완료: docId={}, table={}, key={}, updated={}",
                docId, tableName, keyValue, updated);
    }

    private int countApprovedApprovers(String docId) {
        String sql = "SELECT COUNT(*) FROM ONERP_APP_APPROVER " +
                     "WHERE DOC_ID = ? AND APPROVAL_RESULT_CODE = '1'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, docId);
        return count != null ? count : 0;
    }
}
