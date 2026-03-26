package com.ocic.onerp.hr.management.basic.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.hr.management.basic.dto.request.HrMastrSrchRequest;
import com.ocic.onerp.hr.management.basic.dto.response.HrMastrResponse;
import com.ocic.onerp.hr.management.basic.mapper.HrMastrMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : HrMastrService.java
 * 설명        : 인사마스터 서비스
 * 변경이력    :
 * - 2026.03.05 : LeeSangChan (최초 작성)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HrMastrService {

    private final HrMastrMapper hrMastrMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 인사마스터 목록 조회
     */
    public List<HrMastrResponse> selectHrMastrList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrList(request);
    }

    /**
     * 인사마스터(인사) 조회
     */
    public List<Map<String, Object>> selectHrMastrBasicList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrBasicList(request);
    }

    /**
     * 인사마스터(발령) 조회
     */
    public List<Map<String, Object>> selectHrMastrOrderList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrOrderList(request);
    }

    /**
     * 인사마스터(학력) 조회
     */
    public List<Map<String, Object>> selectHrMastrAcdcrList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrAcdcrList(request);
    }

    /**
     * 인사마스터(가족) 조회
     */
    public List<Map<String, Object>> selectHrMastrFmllyList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrFmllyList(request);
    }

    /**
     * 인사마스터(경력) 조회
     */
    public List<Map<String, Object>> selectHrMastrCreerList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrCreerList(request);
    }

    /**
     * 인사마스터(자격) 조회
     */
    public List<Map<String, Object>> selectHrMastrQllcsList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrQllcsList(request);
    }

    /**
     * 인사마스터(자격 선임) 조회
     */
    public List<Map<String, Object>> selectHrMastrQllcsDtlList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrQllcsDtlList(request);
    }

    /**
     * 인사마스터(상벌) 조회
     */
    public List<Map<String, Object>> selectHrMastrPrizeList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrPrizeList(request);
    }

    /**
     * 인사마스터(교육) 조회
     */
    public List<Map<String, Object>> selectHrMastrEdudeList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrEdudeList(request);
    }

    /**
     * 인사마스터(외국어) 조회
     */
    public List<Map<String, Object>> selectHrMastrFrgnlList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrFrgnlList(request);
    }

    /**
     * 인사마스터(평가) 조회
     */
    public List<Map<String, Object>> selectHrMastrPersonEvalList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrPersonEvalList(request);
    }

    /**
     * 인사마스터(파일) 조회
     */
    public List<Map<String, Object>> selectHrMastrHrFileList(HrMastrSrchRequest request) {
        return hrMastrMapper.selectHrMastrHrFileList(request);
    }

    /**
     * 인사마스터 저장
     */
    @Transactional
    public void saveHrMastrBasic(List<Map<String, Object>> records) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        for (Map<String, Object> record : records) {
            record.put("userId", userId);
            hrMastrMapper.updateHrMastrBasicPapedtl(record);
            hrMastrMapper.mergeHrMastrBasicPaaddrs(record);
            hrMastrMapper.mergeHrMastrBasicPamltbd(record);
        }
    }

    /**
     * 인사마스터(학력) 저장
     */
    @Transactional
    public void saveHrMastrAcdcr(List<Map<String, Object>> records) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        for (Map<String, Object> record : records) {
            record.put("userId", userId);
            String rowStatus = (String) record.get("rowStatus");
            if ("C".equals(rowStatus)) {
                hrMastrMapper.insertHrMastrAcdcr(record);
            } else if ("U".equals(rowStatus)) {
                hrMastrMapper.updateHrMastrAcdcr(record);
            } else if ("D".equals(rowStatus)) {
                hrMastrMapper.deleteHrMastrAcdcr(record);
            }
        }
    }

    /**
     * 인사마스터(가족) 저장
     */
    @Transactional
    public void saveHrMastrFmlly(List<Map<String, Object>> records) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        for (Map<String, Object> record : records) {
            record.put("userId", userId);
            String rowStatus = (String) record.get("rowStatus");
            if ("C".equals(rowStatus)) {
                hrMastrMapper.insertHrMastrFmlly(record);
            } else if ("U".equals(rowStatus)) {
                hrMastrMapper.updateHrMastrFmlly(record);
            } else if ("D".equals(rowStatus)) {
                hrMastrMapper.deleteHrMastrFmlly(record);
            }
        }
    }

    /**
     * 인사마스터(경력) 저장
     */
    @Transactional
    public void saveHrMastrCreer(List<Map<String, Object>> records) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        for (Map<String, Object> record : records) {
            record.put("userId", userId);
            String rowStatus = (String) record.get("rowStatus");
            if ("C".equals(rowStatus)) {
                hrMastrMapper.insertHrMastrCreer(record);
            } else if ("U".equals(rowStatus)) {
                hrMastrMapper.updateHrMastrCreer(record);
            } else if ("D".equals(rowStatus)) {
                hrMastrMapper.deleteHrMastrCreer(record);
            }
        }
    }

    /**
     * 인사마스터(자격) 저장
     */
    @Transactional
    @SuppressWarnings("unchecked")
    public Map<String, Integer> saveHrMastrQllcs(Map<String, Object> request) {
        List<Map<String, Object>> headers = (List<Map<String, Object>>) request.get("headers");
        List<Map<String, Object>> details = (List<Map<String, Object>>) request.get("details");

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        Map<String, Integer> idMapping = new HashMap<>();

        if (headers != null) {
            for (Map<String, Object> record : headers) {
                record.put("userId", userId);
                String rowStatus = (String) record.get("rowStatus");
                if ("C".equals(rowStatus)) {
                    String tempId = String.valueOf(record.get("paqllcsId"));
                    int realId = hrMastrMapper.selectPaqllcsSeq();
                    record.put("paqllcsId", realId);
                    idMapping.put(tempId, realId);
                    hrMastrMapper.insertHrMastrQllcs(record);
                } else if ("U".equals(rowStatus)) {
                    hrMastrMapper.updateHrMastrQllcs(record);
                } else if ("D".equals(rowStatus)) {
                    hrMastrMapper.deleteHrMastrQllcsDtlByParent(record);
                    hrMastrMapper.deleteHrMastrQllcs(record);
                }
            }
        }

        if (details != null) {
            for (Map<String, Object> record : details) {
                record.put("userId", userId);
                String rowStatus = (String) record.get("rowStatus");

                // 마스터가 신규 생성된 경우, 임시 ID를 실제 ID로 변환
                String parentPaqllcsId = String.valueOf(record.get("paqllcsId"));
                if (idMapping.containsKey(parentPaqllcsId)) {
                    record.put("paqllcsId", idMapping.get(parentPaqllcsId));
                }

                if ("C".equals(rowStatus))
                    hrMastrMapper.insertHrMastrQllcsDtl(record);
                else if ("U".equals(rowStatus))
                    hrMastrMapper.updateHrMastrQllcsDtl(record);
                else if ("D".equals(rowStatus))
                    hrMastrMapper.deleteHrMastrQllcsDtl(record);
            }
        }
        return idMapping;
    }

    /**
     * 인사마스터(상벌) 저장
     */
    @Transactional
    public void saveHrMastrPrize(List<Map<String, Object>> records) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        for (Map<String, Object> record : records) {
            record.put("userId", userId);
            String rowStatus = (String) record.get("rowStatus");
            if ("C".equals(rowStatus))
                hrMastrMapper.insertHrMastrPrize(record);
            else if ("U".equals(rowStatus))
                hrMastrMapper.updateHrMastrPrize(record);
            else if ("D".equals(rowStatus))
                hrMastrMapper.deleteHrMastrPrize(record);
        }
    }

    /**
     * 인사마스터(교육) 저장
     */
    @Transactional
    public void saveHrMastrEdude(List<Map<String, Object>> records) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        for (Map<String, Object> record : records) {
            record.put("userId", userId);
            String rowStatus = (String) record.get("rowStatus");
            if ("C".equals(rowStatus))
                hrMastrMapper.insertHrMastrEdude(record);
            else if ("U".equals(rowStatus))
                hrMastrMapper.updateHrMastrEdude(record);
            else if ("D".equals(rowStatus))
                hrMastrMapper.deleteHrMastrEdude(record);
        }
    }

    /**
     * 인사마스터(외국어) 저장
     */
    @Transactional
    public void saveHrMastrFrgnl(List<Map<String, Object>> records) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        for (Map<String, Object> record : records) {
            record.put("userId", userId);
            String rowStatus = (String) record.get("rowStatus");
            if ("C".equals(rowStatus))
                hrMastrMapper.insertHrMastrFrgnl(record);
            else if ("U".equals(rowStatus))
                hrMastrMapper.updateHrMastrFrgnl(record);
            else if ("D".equals(rowStatus))
                hrMastrMapper.deleteHrMastrFrgnl(record);
        }
    }

    /**
     * 인사마스터(파일) 저장
     */
    @Transactional
    public void saveHrMastrHrFile(List<Map<String, Object>> records) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        for (Map<String, Object> record : records) {
            record.put("userId", userId);
            String rowStatus = (String) record.get("rowStatus");
            if ("C".equals(rowStatus))
                hrMastrMapper.insertHrMastrHrFile(record);
            else if ("U".equals(rowStatus))
                hrMastrMapper.updateHrMastrHrFile(record);
            else if ("D".equals(rowStatus))
                hrMastrMapper.deleteHrMastrHrFile(record);
        }
    }

    /**
     * 생일 변환 (구소스 P_INSA_SUNLUN.SQL 참조)
     */
    public Map<String, Object> searchSunlun(Map<String, Object> request) {
        String birthType = (String) request.get("asBirthType");
        Map<String, Object> result = new HashMap<>();
        result.put("asBdateCon1", "");
        result.put("asBdateCon2", "");

        if ("1".equals(birthType)) {
            // 양력 -> 음력
            String lunarDate = hrMastrMapper.selectLunarDate(request);
            if (lunarDate != null) {
                result.put("asBdateCon1", lunarDate);
            }
        } else if ("2".equals(birthType)) {
            // 음력 -> 양력
            Map<String, Object> solarDates = hrMastrMapper.selectSolarDate(request);
            if (solarDates != null) {
                result.put("asBdateCon1", solarDates.get("AS_BDATE_CON1"));
                result.put("asBdateCon2", solarDates.get("AS_BDATE_CON2"));
            }
        }
        return result;
    }
}
