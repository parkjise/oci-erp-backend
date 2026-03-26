package com.ocic.onerp.com.popup.service;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocic.onerp.com.popup.dto.request.AdresInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AdresInqirePopupListResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : AdresInqirePopupService.java (fcm-service)
 * 설명 : 주소 조회 팝업 서비스 (Proxy)
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AdresInqirePopupService {

    @Value("${juso.api.url}")
    private String jusoApiUrl;

    @Value("${juso.api.key}")
    private String jusoApiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 주소 조회 팝업 목록 조회 (Proxy)
     */
    public List<AdresInqirePopupListResponse> selectAdresInqirePopupList(AdresInqirePopupSrchRequest request) {
        log.debug("주소 조회 팝업 목록 조회 요청: {}", request);

        try {
            String encodedKey = URLEncoder.encode(jusoApiKey, StandardCharsets.UTF_8.toString());
            String encodedKeyword = URLEncoder.encode(request.getKeyword(), StandardCharsets.UTF_8.toString());

            // 외부 API 호출
            URI uri = UriComponentsBuilder.fromHttpUrl(jusoApiUrl)
                    .queryParam("confmKey", encodedKey)
                    .queryParam("currentPage", request.getCurrentPage() > 0 ? request.getCurrentPage() : 1)
                    .queryParam("countPerPage", request.getCountPerPage() > 0 ? request.getCountPerPage() : 10)
                    .queryParam("keyword", encodedKeyword)
                    .queryParam("resultType", "json")
                    .build(true)
                    .toUri();

            String responseString = restTemplate.getForObject(uri, String.class);

            // 응답 파싱
            JsonNode root = objectMapper.readTree(responseString);
            JsonNode results = root.path("results");
            JsonNode common = results.path("common");
            String errorCode = common.path("errorCode").asText();

            if (!"0".equals(errorCode)) {
                String errorMessage = common.path("errorMessage").asText();
                log.error("주소 API 오류: [{}] {}", errorCode, errorMessage);
                throw new RuntimeException("주소 조회 중 오류가 발생했습니다: " + errorMessage);
            }

            JsonNode jusoList = results.path("juso");
            List<AdresInqirePopupListResponse> responseList = new ArrayList<>();
            String totalCount = common.path("totalCount").asText();

            if (jusoList.isArray()) {
                for (JsonNode node : jusoList) {
                    AdresInqirePopupListResponse item = new AdresInqirePopupListResponse();
                    item.setRoadAddr(node.path("roadAddr").asText());
                    item.setJibunAddr(node.path("jibunAddr").asText());
                    item.setZipNo(node.path("zipNo").asText());
                    item.setTotalCount(totalCount);
                    responseList.add(item);
                }
            }
            return responseList;

        } catch (Exception e) {
            log.error("주소 API 호출 중 예외 발생", e);
            // 빈 리스트 반환 또는 예외 throw 결정. 여기서는 빈 리스트 반환.
            return Collections.emptyList();
        }
    }
}
