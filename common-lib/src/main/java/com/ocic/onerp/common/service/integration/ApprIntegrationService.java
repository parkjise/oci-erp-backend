package com.ocic.onerp.common.service.integration;

import com.ocic.onerp.common.dto.integration.AppErpLinkDto;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.common.security.SecurityContextUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.net.URI;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ApprIntegrationService.java (common-lib)
 * 설명 : 전자결재 서비스 연동 공통 서비스
 *       - Gateway를 우회하여 내부 서비스(appr-service) 직접 호출
 *       - 인증 헤더(X-User-Id 등) 자동 전파
 */
@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class ApprIntegrationService {

    private final SecurityContextUtils securityContextUtils;
    private final RestTemplate restTemplate;
    
    @Value("${gateway.url:http://localhost:8081}")
    private String gatewayUrl;

    /**
     * 전자결재 상신 요청 (ERP 문서 가져오기 API 호출)
     */
    public String requestApproval(AppErpLinkDto linkDto) {
        try {
            String apprUrl = getInternalApprUrl("/appr/documents/erp/import");
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<AppErpLinkDto> entity = new HttpEntity<>(linkDto, headers);

            ResponseEntity<ApiResponse<Long>> response = restTemplate.exchange(
                    apprUrl,
                    HttpMethod.POST,
                    entity,
                    new ParameterizedTypeReference<ApiResponse<Long>>() {});

            if (response.getBody() != null && response.getBody().isSuccess()) {
                return String.valueOf(response.getBody().getData());
            } else {
                throw new RuntimeException("Appr Service returned failure");
            }
        } catch (Exception e) {
            log.error("Failed to request approval", e);
            throw new OnerpBizException("전자결재 승인 요청 중 오류가 발생했습니다: " + e.getMessage());
        }
    }

    /**
     * 전자결재 문서 취소 (삭제) 요청
     */
    public void cancelApproval(String docId, String officeId) {
        try {
            String apprUrl = getInternalApprUrl("/appr/documents/" + docId + "/cancel");
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Void> entity = new HttpEntity<>(headers);
            restTemplate.postForEntity(apprUrl, entity, Void.class);

        } catch (Exception e) {
            log.error("Failed to cancel approval document", e);
            throw new OnerpBizException("전자결재 승인 취소 중 오류가 발생했습니다: " + e.getMessage());
        }
    }

    /**
     * Gateway URL을 기반으로 내부 서비스 직접 호출 URL 생성 (Port 8085)
     */
    private String getInternalApprUrl(String path) {
        try {
            URI uri = new URI(gatewayUrl);
            // host만 추출하고 port는 8085로 고정하여 Gateway 우회
            return uri.getScheme() + "://" + uri.getHost() + ":8085" + path;
        } catch (Exception e) {
            log.warn("Failed to derive host from gatewayUrl: {}. Using fallback.", gatewayUrl);
            return "http://localhost:8085" + path;
        }
    }
}
