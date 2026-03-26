/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TaxBillApiClient.java (fcm-service)
 * 설명        : 텍스빌365 전자세금계산서 외부 API 클라이언트
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 * - 2026.03.03 : API 키/채널 설정 외부화, 타임아웃 30초로 증가
 */
package com.ocic.onerp.fcm.ar.sales.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.Collections;
import java.util.Map;

@Slf4j
@Component
public class TaxBillApiClient {

    private final RestTemplate restTemplate;
    private final String apiUrl;
    private final String apiKey;
    private final String reqChannel;

    public TaxBillApiClient(
            RestTemplateBuilder builder,
            @Value("${taxbill.api.url:https://sap-api.taxbill365.com/SapGate}") String apiUrl,
            @Value("${taxbill.api.key:}") String apiKey,
            @Value("${taxbill.api.channel:TAXX60}") String reqChannel,
            @Value("${taxbill.api.timeout-ms:30000}") int timeoutMs) {
        this.apiUrl = apiUrl;
        this.apiKey = apiKey;
        this.reqChannel = reqChannel;
        this.restTemplate = builder
                .setConnectTimeout(Duration.ofMillis(timeoutMs))
                .setReadTimeout(Duration.ofMillis(timeoutMs))
                .build();
    }

    /** API 인증키 반환 */
    public String getApiKey() {
        return apiKey;
    }

    /** 요청 채널코드 반환 */
    public String getReqChannel() {
        return reqChannel;
    }

    /**
     * 텍스빌365 API 호출
     *
     * @param requestData 요청 데이터 (API_CRTS_KEY, API_SVC_ID 등 포함)
     * @return 응답 데이터 (오류 시 빈 Map)
     */
    @SuppressWarnings("unchecked")
    public Map<String, Object> callTaxBillApi(Map<String, Object> requestData) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestData, headers);

        log.info("텍스빌 API 호출: url={}, svcId={}", apiUrl, requestData.get("API_SVC_ID"));

        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                    apiUrl, HttpMethod.POST, requestEntity, Map.class);
            Map<String, Object> body = response.getBody() != null ? response.getBody() : Collections.emptyMap();
            log.info("텍스빌 API 응답: RES_CD={}", body.get("RES_CD"));
            return body;
        } catch (HttpClientErrorException e) {
            log.error("텍스빌 API 호출 실패 (HTTP 오류): status={}, body={}", e.getStatusCode(), e.getResponseBodyAsString());
            return Collections.emptyMap();
        } catch (ResourceAccessException e) {
            log.error("텍스빌 API 호출 실패 (네트워크 오류): {}", e.getMessage());
            return Collections.emptyMap();
        }
    }
}
