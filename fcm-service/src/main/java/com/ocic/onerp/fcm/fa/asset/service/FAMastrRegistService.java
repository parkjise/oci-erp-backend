
package com.ocic.onerp.fcm.fa.asset.service;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistDetail;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistMaster;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistSaveRequest;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistDetailSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistDeleteCheck;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistTransSrchRequest;
import com.ocic.onerp.fcm.fa.asset.mapper.FAMastrRegistMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FAMastrRegistService {

    private final FAMastrRegistMapper mapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 고정자산 마스터 목록 조회
     */
    @Transactional(readOnly = true)
    public List<FAMastrRegistMaster> selectMasterList(FAMastrRegistSrchRequest request) {
        return mapper.selectHeaderList(request);
    }

    /**
     * 고정자산 디테일(이력) 목록 조회
     */
    @Transactional(readOnly = true)
    public List<FAMastrRegistDetail> selectDetailList(String officeId, String assetCode) {
        FAMastrRegistDetailSrchRequest request = FAMastrRegistDetailSrchRequest.builder()
                .asOfficeId(officeId)
                .asAssetCode(assetCode)
                .asGCurr("KRW")
                .asGCurrDeci(0)
                .asGCurrFormat("#,##0")
                .build();

        return mapper.selectDetailList(request);
    }

    /**
     * 사업장간이동 검색 조회
     */
    @Transactional(readOnly = true)
    public List<FAMastrRegistMaster> selectTransAssetFind(String officeId, String orgId, String dateFr, String dateTo,
            String find) {
        FAMastrRegistTransSrchRequest request = new FAMastrRegistTransSrchRequest();
        request.setAsOfficeId(officeId);
        request.setAsOrgId(orgId);
        request.setAsDateFr(dateFr);
        request.setAsDateTo(dateTo);
        request.setAsFind(find);
        return mapper.selectTransAssetFind(request);
    }

    /**
     * 비망가액 조회
     */
    @Transactional(readOnly = true)
    public BigDecimal selectSalvageValue(String officeId) {
        return mapper.selectSalvageValue(officeId);
    }

    /**
     * 고정자산 저장
     */
    @Transactional
    public void save(FAMastrRegistSaveRequest request) {
        FAMastrRegistMaster header = request.getHeader();
        if (header != null) {
            saveSingleMaster(header);
        }

        List<FAMastrRegistDetail> detailList = request.getDetailList();
        if (detailList != null && !detailList.isEmpty()) {
            saveHistoryList(detailList);
        }
    }

    private void saveHistoryList(List<FAMastrRegistDetail> detailList) {
        String currentUserId = securityContextUtils.getCurrentUserIdOrSystem();

        for (FAMastrRegistDetail detail : detailList) {
            String status = detail.getRowStatus();
            detail.setLastUpdatedBy(currentUserId);

            if ("C".equals(status)) {
                detail.setCreatedBy(currentUserId);
                if (detail.getSeq() == null || "".equals(detail.getSeq())) {
                    String nextSeq = mapper.selectMaxSeq(detail.getOfficeId(), detail.getAssetCode());
                    detail.setSeq(nextSeq);
                }
                if (detail.getAssetHistId() == null || "".equals(detail.getAssetHistId())) {
                    detail.setAssetHistId(mapper.selectAssetHistorySeq().toString());
                }
                mapper.insertHistory(detail);

            } else if ("U".equals(status)) {
                mapper.updateHistory(detail);

            } else if ("D".equals(status)) {
                mapper.deleteHistory(detail);
            }
        }
    }

    private void saveSingleMaster(FAMastrRegistMaster master) {
        String status = master.getRowStatus();
        String currentUserId = securityContextUtils.getCurrentUserIdOrSystem();

        if ("C".equals(status)) {
            if (mapper.selectCountByAssetCode(master.getOfficeId(), master.getAssetCode()) > 0) {
                throw new OnerpBizException("해당 자산이 등록되어 있습니다. 확인 바랍니다.");
            }

            Long masterId = mapper.selectAssetMasterSeq();
            master.setMasterId(String.valueOf(masterId));
            master.setCreatedBy(currentUserId);
            master.setLastUpdatedBy(currentUserId);

            mapper.insertHeader(master);
            createInitialHistory(master);

        } else if ("U".equals(status)) {
            master.setLastUpdatedBy(currentUserId);
            mapper.updateHeader(master);
        } else if ("D".equals(status)) {
            FAMastrRegistDeleteCheck check = mapper.selectHistoryCheckForDelete(master);

            if (check.getCnt() > 1) {
                throw new OnerpBizException("이미 추가 이력이 존재합니다! 이력삭제 후 Master 삭제 가능합니다!");
            }
            if (check.getMaxAccSlpId() != null && check.getMaxAccSlpId().compareTo(BigDecimal.ZERO) > 0) {
                throw new OnerpBizException("이미 전표생성된 이력이 존재합니다! 전표삭제 후 Master 삭제 가능합니다!");
            }
            if (check.getMaxInterfaceId() != null && check.getMaxInterfaceId().compareTo(BigDecimal.ZERO) > 0) {
                throw new OnerpBizException("자산대체처리에서 등재한 자산입니다! 자산대체처리에서 삭제 가능합니다!");
            }

            mapper.deleteHistoryByAssetCode(master);
            mapper.deleteHeader(master);
        }
    }

    private void createInitialHistory(FAMastrRegistMaster master) {
        String currentUserId = securityContextUtils.getCurrentUserIdOrSystem();

        FAMastrRegistDetail history = new FAMastrRegistDetail();
        history.setOfficeId(master.getOfficeId());
        history.setAssetCode(master.getAssetCode());
        history.setSeq("1");
        history.setTransDate(master.getOccurredDate());

        String transType = "Y".equals(master.getOpeningBalance()) ? "00" : "10";
        history.setType(transType);
        history.setCurr("KRW");
        history.setExRateType("User");
        history.setExRate(BigDecimal.ONE);
        history.setDrAmtF(master.getAssetAmount());
        history.setCrAmtF(BigDecimal.ZERO);
        history.setDrAmt(master.getAssetAmount());
        history.setCrAmt(BigDecimal.ZERO);
        history.setRemark(
                master.getOccurredDate() + "신규등록(" + master.getAssetCode() + "-" + master.getAssetName() + ")");
        history.setOpeningBalance(master.getOpeningBalance());
        history.setCreatedBy(currentUserId);
        history.setLastUpdatedBy(currentUserId);
        history.setInterfaceId(master.getInterfaceId());
        history.setAssetHistId(mapper.selectAssetHistorySeq().toString());
        history.setMasterId(master.getMasterId());
        history.setApAcctCde(master.getApAcctCde());
        history.setThisBasicAmt(master.getBasicThisYearAmt());
        history.setThisYearP(master.getAdditionAmount());
        history.setThisYearM(master.getRemoveAmount());
        history.setThisYearDepreAmt(master.getReserveAmt());
        history.setDepreciatedAmt(master.getAccuReserveAmt());
        history.setSrcType(master.getSrcType());
        history.setSrcId(master.getSrcId());
        history.setSrcKey(master.getSrcKey());
        history.setDeptCde(master.getDeptCde());
        history.setLocation(master.getLocation());
        history.setOrgId(master.getOrgId());
        history.setDvs(master.getDvs());
        history.setAssetValue(master.getAssetAmount());
        history.setAccuDemageAmt(master.getAccuDamageAmt());

        BigDecimal remain = (master.getBasicAssetAmount() != null ? master.getBasicAssetAmount() : BigDecimal.ZERO)
                .subtract(master.getAccuReserveAmt() != null ? master.getAccuReserveAmt() : BigDecimal.ZERO);
        history.setRemainDepreAmt(remain);
        history.setThisPeriodP(master.getAdditionAmount());

        mapper.insertHistory(history);
    }

    /**
     * 자산코드 자동 생성
     */
    @Transactional(readOnly = true)
    public String generateAssetCode(String officeId, String lcode, String scode) {
        // 1. 자동생성 설정 확인
        String autoNumConfig = mapper.selectAutoNumConfig();

        if (!"Y".equals(autoNumConfig)) {
            // 자동생성이 아닌 경우 빈 문자열 반환
            return "";
        }

        // 2. 최대 시퀀스 조회
        String maxSeq = mapper.selectMaxAssetCodeSeq(officeId, lcode, scode);

        // 3. 시퀀스 증가
        int nextSeq = Integer.parseInt(maxSeq) + 1;

        // 4. 자산코드 생성: LCODE(2자리) + SCODE(2자리) + 일련번호(6자리)
        String assetCode = lcode + scode + String.format("%06d", nextSeq);

        return assetCode;
    }

    /**
     * 감가상각 마감 최종 년월 조회 (이력 저장 전 검증용)
     */
    public String selectMaxTransYyyymm(String officeId, String assetCode) {
        return mapper.selectMaxTransYyyymm(officeId, assetCode);
    }

    /**
     * 해당 자산의 해당 연도 이력 건수 조회 (년 이월 판단용)
     */
    public int selectAssetCountByYear(String officeId, String assetCode, String transDate) {
        return mapper.selectAssetCountByYear(officeId, assetCode, transDate);
    }
}
