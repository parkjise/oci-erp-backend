package com.ocic.onerp.fcm.fa.asset.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcStatusResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcActionRequest;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcSearchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcGlData;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcAssetDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcHistoryDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcSlipDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcSlipHeaderDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcGlInterfaceRequest;
import com.ocic.onerp.fcm.fa.asset.mapper.DeprCalcMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class DeprCalcService {

    private final DeprCalcMapper mapper;

    public List<DeprCalcDto> selectHeaderList(DeprCalcSearchRequest request) {
        return mapper.selectHeaderList(request);
    }

    public List<DeprCalcGlData> selectGlData(DeprCalcSearchRequest request) {
        return mapper.selectGlData(request);
    }

    public DeprCalcStatusResponse selectChkNextMth(DeprCalcSearchRequest request) {
        int cnt = mapper.checkNextMonthHistory(request);
        if (cnt > 0) {
            return DeprCalcStatusResponse.builder()
                    .status("FAIL")
                    .message("다음달의 진행처리분을 먼저 삭제 후 작업하세요!")
                    .build();
        } else {
            return DeprCalcStatusResponse.builder()
                    .status("OK")
                    .build();
        }
    }

    public DeprCalcStatusResponse selectChkThisMth(DeprCalcSearchRequest request) {
        int cnt = mapper.checkThisMonthHistory(request);
        if (cnt > 0) {
            return DeprCalcStatusResponse.builder()
                    .status("FAIL")
                    .message("해당 월의 감가상각 자료가 존재합니다!")
                    .build();
        } else {
            return DeprCalcStatusResponse.builder()
                    .status("OK")
                    .build();
        }
    }

    /**
     * 감가상각 계산 (P_CRT_DEPRE 대체)
     */
    public void calDepreciation(DeprCalcActionRequest request) {
        String officeId = request.getOfficeId();
        String yymmdd = request.getYymmdd(); // YYYYMMDD
        String userId = "SYSTEM"; // TODO: get from session

        LocalDate stndDate = LocalDate.parse(yymmdd, DateTimeFormatter.ofPattern("yyyyMMdd"));
        String stndDateStr = yymmdd;

        // 1. 대상 자산 Loop
        List<DeprCalcAssetDto> assetList = mapper.selectAssetListForDepr(request);

        for (DeprCalcAssetDto asset : assetList) {
            String assetCode = asset.getAssetCode();
            String prospectiveYn = asset.getProspectiveYn() != null ? asset.getProspectiveYn() : "N";
            BigDecimal accTerm = asset.getAccTerm(); // 내용연수
            String calDepreYn = asset.getCalDepreYn() != null ? asset.getCalDepreYn() : "Y";

            LocalDate deprnStartDate = dateToLocalDate(asset.getDeprnStartDate());

            // DEPRN_START_DATE가 null인 경우 skip
            if (deprnStartDate == null) {
                continue;
            }

            LocalDate lastDayStnd = stndDate.with(TemporalAdjusters.lastDayOfMonth());
            LocalDate lastDayStart = deprnStartDate.with(TemporalAdjusters.lastDayOfMonth());

            // 잔여개월수 계산
            long monthsDiff = ChronoUnit.MONTHS.between(lastDayStart, lastDayStnd);
            BigDecimal pastedMonths = BigDecimal.valueOf(monthsDiff);
            BigDecimal restedMonths = (accTerm != null) ? accTerm.subtract(pastedMonths) : BigDecimal.ZERO;

            BigDecimal assetValue = asset.getAssetValue() != null ? asset.getAssetValue() : BigDecimal.ZERO;
            BigDecimal remainDepreAmt = asset.getRemainDepreAmt() != null ? asset.getRemainDepreAmt() : BigDecimal.ZERO;
            BigDecimal salvageValue = asset.getSalvageValue() != null ? asset.getSalvageValue() : BigDecimal.ZERO;
            BigDecimal accRate = asset.getAccRate() != null ? asset.getAccRate() : BigDecimal.ZERO;
            String deprnMethod = asset.getDeprnMethod();

            BigDecimal depreciableAssets;

            // 자산가액 가져오기
            if ("Y".equals(prospectiveYn)) {
                depreciableAssets = remainDepreAmt;
                if (restedMonths.compareTo(BigDecimal.ONE) < 0) {
                    depreciableAssets = assetValue;
                }
            } else {
                depreciableAssets = assetValue;
            }

            BigDecimal deprnAmtF = BigDecimal.ZERO;
            LocalDate newMaturedDate = dateToLocalDate(asset.getMaturedDate());

            // Prospective 인 경우
            if ("Y".equals(prospectiveYn) && depreciableAssets.compareTo(BigDecimal.ZERO) > 0) {
                if (restedMonths.compareTo(BigDecimal.ONE) >= 0) {
                    // 미상각잔액 / 잔여월수 (원단위 절사)
                    deprnAmtF = depreciableAssets.divide(restedMonths, 0, RoundingMode.FLOOR);

                    if (restedMonths.compareTo(BigDecimal.ONE) == 0) {
                        deprnAmtF = remainDepreAmt.subtract(salvageValue);
                        newMaturedDate = stndDate;
                    } else {
                        newMaturedDate = dateToLocalDate(asset.getMaturedDate());
                    }
                } else {
                    // Prospective 증액 시 일반 상각 로직
                    Object[] result = calcNormalDepreciation(deprnMethod, depreciableAssets, accRate, accTerm,
                            remainDepreAmt, salvageValue, stndDate, asset);
                    deprnAmtF = (BigDecimal) result[0];
                    newMaturedDate = (LocalDate) result[1];
                    restedMonths = (BigDecimal) result[2];
                }
            } else {
                // 일반 상각
                Object[] result = calcNormalDepreciation(deprnMethod, depreciableAssets, accRate, accTerm,
                        remainDepreAmt, salvageValue, stndDate, asset);
                deprnAmtF = (BigDecimal) result[0];
                newMaturedDate = (LocalDate) result[1];
                restedMonths = (BigDecimal) result[2];
            }

            BigDecimal exRate = asset.getExRate() != null ? asset.getExRate() : BigDecimal.ONE;
            BigDecimal deprnAmt = deprnAmtF.multiply(exRate).setScale(0, RoundingMode.HALF_UP);

            // 최종 History 정보 조회
            DeprCalcHistoryDto lastHist = mapper.selectAssetHistoryLast(officeId, assetCode, asset.getSeq());

            // 초기값 설정
            BigDecimal vThisBasicAmt = BigDecimal.ZERO;
            BigDecimal vThisYearP = BigDecimal.ZERO;
            BigDecimal vThisYearM = BigDecimal.ZERO;
            BigDecimal vThisPeriodP = BigDecimal.ZERO;
            BigDecimal vThisPeriodM = BigDecimal.ZERO;
            BigDecimal vThisYearDepreExp = BigDecimal.ZERO;
            BigDecimal vThisPeriodDepreAmt = BigDecimal.ZERO;
            BigDecimal vThisYearDepreAmt = BigDecimal.ZERO;
            BigDecimal vDepreciatedAmt = BigDecimal.ZERO;
            BigDecimal vRemainDepreAmt = BigDecimal.ZERO;
            BigDecimal vAssetValue = BigDecimal.ZERO;
            String vLastTransDate = "";

            if (lastHist != null) {
                vThisBasicAmt = lastHist.getThisBasicAmt() != null ? lastHist.getThisBasicAmt() : BigDecimal.ZERO;
                vThisYearP = lastHist.getThisYearP() != null ? lastHist.getThisYearP() : BigDecimal.ZERO;
                vThisYearM = lastHist.getThisYearM() != null ? lastHist.getThisYearM() : BigDecimal.ZERO;
                vThisYearDepreExp = lastHist.getAssetValue() != null ? lastHist.getAssetValue() : BigDecimal.ZERO;
                vThisPeriodDepreAmt = lastHist.getThisPeriodDepreAmt() != null ? lastHist.getThisPeriodDepreAmt()
                        : BigDecimal.ZERO;
                vThisYearDepreAmt = lastHist.getThisYearDepreAmt() != null ? lastHist.getThisYearDepreAmt()
                        : BigDecimal.ZERO;
                vDepreciatedAmt = lastHist.getDepreciatedAmt() != null ? lastHist.getDepreciatedAmt() : BigDecimal.ZERO;
                vRemainDepreAmt = lastHist.getRemainDepreAmt() != null ? lastHist.getRemainDepreAmt() : BigDecimal.ZERO;
                vAssetValue = lastHist.getAssetValue() != null ? lastHist.getAssetValue() : BigDecimal.ZERO;
                vLastTransDate = lastHist.getTransDateStr() != null ? lastHist.getTransDateStr() : "";
            }

            // 년 이월 시 리셋 (매년 1월)
            if (vLastTransDate.length() >= 4 && stndDateStr.length() >= 6) {
                String lastYear = vLastTransDate.substring(0, 4);
                String stndYear = stndDateStr.substring(0, 4);
                String stndMonth = stndDateStr.substring(4, 6);

                if (!lastYear.equals(stndYear) && "01".equals(stndMonth)) {
                    vThisBasicAmt = vAssetValue;
                    vThisYearP = BigDecimal.ZERO;
                    vThisYearM = BigDecimal.ZERO;
                    vThisYearDepreAmt = BigDecimal.ZERO;
                    vThisPeriodP = BigDecimal.ZERO;
                    vThisPeriodM = BigDecimal.ZERO;
                }
            }

            // 감가상각액 재계산
            if ("Y".equals(calDepreYn)) {
                // 국고보조금 처리
                String governmentSubsidiesYn = asset.getGovernmentSubsidiesYn() != null
                        ? asset.getGovernmentSubsidiesYn()
                        : "N";

                if ("Y".equals(governmentSubsidiesYn)) {
                    vThisPeriodDepreAmt = deprnAmt.compareTo(BigDecimal.ZERO) < 0 ? deprnAmt : deprnAmt.negate();
                } else {
                    vThisPeriodDepreAmt = deprnAmt;
                }

                vThisYearDepreAmt = vThisYearDepreAmt.add(deprnAmt);
                vDepreciatedAmt = vDepreciatedAmt.add(deprnAmt);
                vRemainDepreAmt = vRemainDepreAmt.subtract(deprnAmt);
            }

            // 감가상각 라인 생성 조건
            if ("Y".equals(calDepreYn) && depreciableAssets.compareTo(BigDecimal.ZERO) != 0) {
                DeprCalcHistoryDto insertParam = DeprCalcHistoryDto.builder()
                        .officeId(officeId)
                        .assetCode(assetCode)
                        .seq(mapper.selectMaxAssetSeq(officeId, assetCode))
                        .transDateStr(yymmdd)
                        .type("50")
                        .curr(asset.getCurr())
                        .exRateType(asset.getExRateType())
                        .exRate(exRate)
                        .drAmtF(BigDecimal.ZERO)
                        .crAmtF(BigDecimal.ZERO)
                        .drAmt(BigDecimal.ZERO)
                        .crAmt(BigDecimal.ZERO)
                        .remark(yymmdd.substring(0, 6) + "감가상각(" + assetCode + "-" + asset.getAssetName() + ")")
                        .openingBalance("N")
                        .userId(userId)
                        .masterId(asset.getMasterId())
                        .thisBasicAmt(vThisBasicAmt)
                        .thisYearP(vThisYearP)
                        .thisYearM(vThisYearM)
                        .thisPeriodP(vThisPeriodP)
                        .thisPeriodM(vThisPeriodM)
                        .thisYearDepreExp(vThisYearDepreExp)
                        .thisPeriodDepreAmt(vThisPeriodDepreAmt)
                        .thisYearDepreAmt(vThisYearDepreAmt)
                        .depreciatedAmt(vDepreciatedAmt)
                        .remainDepreAmt(vRemainDepreAmt)
                        .assetValue(vAssetValue)
                        .deptCde(asset.getDeptCde())
                        .location(asset.getLocation())
                        .orgId(asset.getOrgId())
                        .dvs(asset.getDvs())
                        .accuDemageAmt(asset.getAccuDemageAmt())
                        .build();

                mapper.insertAssetHistory(insertParam);
            }
        }
    }

    // 일반상각 계산 로직 분리
    private Object[] calcNormalDepreciation(String deprnMethod, BigDecimal depreciableAssets, BigDecimal accRate,
            BigDecimal accTerm, BigDecimal remainDepreAmt, BigDecimal salvageValue, LocalDate stndDate,
            DeprCalcAssetDto asset) {
        BigDecimal deprnAmtF = BigDecimal.ZERO;
        LocalDate newMaturedDate = dateToLocalDate(asset.getMaturedDate());
        BigDecimal restedMonths = BigDecimal.ZERO;
        String governmentSubsidiesYn = asset.getGovernmentSubsidiesYn() != null ? asset.getGovernmentSubsidiesYn()
                : "N";

        if ("1".equals(deprnMethod)) { // 정액법
            if (accTerm == null || accTerm.compareTo(BigDecimal.ZERO) == 0) {
                deprnAmtF = BigDecimal.ZERO;
            } else {
                // (자산가액 - 비망가액) / 내용연수
                BigDecimal depBase = (depreciableAssets != null ? depreciableAssets : BigDecimal.ZERO)
                        .subtract(salvageValue != null ? salvageValue : BigDecimal.ZERO);
                deprnAmtF = depBase.divide(accTerm, 0, RoundingMode.FLOOR);
            }

            // 마지막 월 처리
            if (remainDepreAmt.subtract(salvageValue).subtract(deprnAmtF).compareTo(BigDecimal.ZERO) < 0
                    && "N".equals(governmentSubsidiesYn)) {
                deprnAmtF = remainDepreAmt.subtract(salvageValue);
                newMaturedDate = stndDate;
                restedMonths = BigDecimal.ONE;
            }
        } else { // 정률법
            // 자산가액 * 상각율 / 12
            deprnAmtF = (depreciableAssets != null ? depreciableAssets : BigDecimal.ZERO)
                    .multiply(accRate != null ? accRate : BigDecimal.ZERO)
                    .divide(BigDecimal.valueOf(12), 0, RoundingMode.FLOOR);

            // 마지막 월 처리
            if (remainDepreAmt.subtract(salvageValue).subtract(deprnAmtF).compareTo(BigDecimal.ZERO) < 0) {
                deprnAmtF = remainDepreAmt.subtract(salvageValue);
                newMaturedDate = stndDate;
                restedMonths = BigDecimal.ONE;
            }
        }

        return new Object[] { deprnAmtF, newMaturedDate, restedMonths };
    }

    /**
     * 감가상각 취소 (delDepreciation)
     */
    public void delDepreciation(DeprCalcActionRequest request) {
        // Validation checkNextMonthHistory 등은 Controller에서 호출하거나 여기서 호출
        mapper.updateAssetMasterCancel(request);
        mapper.deleteAssetHistoryCancel(request);
    }

    /**
     * 전표 생성 (P_CRT_DEPRE_SLIP 대체)
     */
    public void crtDepreSlip(DeprCalcActionRequest request) {
        String existingSlipId = mapper.selectExistingSlipId(request);
        if (existingSlipId != null) {
            throw new RuntimeException("이미 생성된 전표가 있습니다. 생성할 수 없습니다.");
        }

        String jobId = "FA" + String.format("%09d", mapper.selectGlInterfaceSeq());
        // ... GL Interface Insert Loop
        List<DeprCalcSlipDto> slipList = mapper.selectDepreciationSlipList(request);
        int lineNum = 0;
        for (DeprCalcSlipDto slip : slipList) {
            lineNum++;
            // DTO 구성 후 insertGlInterface 호출
            // TODO: ASIS 프로시저 참고하여 정확한 값 설정 필요
            DeprCalcGlInterfaceRequest interfaceReq = DeprCalcGlInterfaceRequest.builder()
                    .jobId(jobId) // FA + 시퀀스 형태로 저장
                    .officeId(slip.getOfficeId())
                    .deptAckSlp(request.getOfficeId()) // 임시: officeId로 설정 (ASIS 확인 필요)
                    .dateAckSlp(request.getYymmdd()) // 전표일자
                    .makeDept(request.getOfficeId()) // 작성부서 (임시: officeId)
                    .slipType("F") // 전표유형: F(고정자산) - 1글자 제한
                    .slipSrc("F") // 전표출처: F(고정자산) - 1글자 제한
                    .orgId(slip.getOrgId()) // 조직 ID (헤더)
                    .sourceTable("ASSET_HISTORY") // 원천 테이블
                    .keyFieldNames("MASTER_ID,SEQ") // 키 필드명
                    .keyDataType("NUMBER,NUMBER") // 키 데이터 타입
                    .keyValue("") // 키 값 (임시 빈값)
                    .reference1("감가상각") // 참조1
                    .currUnit("KRW") // 통화단위
                    .description("감가상각 전표") // 헤더 설명
                    .status("N") // 상태: N(신규)
                    .userId("ADMIN") // 사용자 ID (임시)
                    .glDate(request.getYymmdd()) // GL 일자
                    .drCrType(slip.getDrCrType()) // 차변/대변 구분
                    .amount(slip.getAmt()) // 금액
                    .amountFr(slip.getAmt()) // 외화금액 (동일)
                    .dvs(slip.getDvs()) // 사업장
                    .orgIdDetail(slip.getOrgId()) // 조직 ID (상세)
                    .accountCode(slip.getAccCde()) // 계정코드
                    .cstCde(slip.getCstCde()) // 코스트센터
                    .pssnDept(slip.getDeptCde()) // 부서코드
                    .itemCode(slip.getItemCode()) // 품목코드
                    .itemSegment1(slip.getItemGroup1()) // 품목그룹1
                    .itemSegment2(slip.getItemGroup2()) // 품목그룹2
                    .itemSegment3(slip.getItemGroup3()) // 품목그룹3
                    .curr(slip.getCurr()) // 통화
                    .exchgRate(slip.getExRate()) // 환율
                    .exRateType(slip.getExRateType()) // 환율유형
                    .lineNumber(lineNum) // 라인번호
                    .lineDescription("감가상각") // 라인 설명
                    .fromSource("FA_DEPR") // 출처
                    .build();
            mapper.insertGlInterface(interfaceReq);
        }

        // 자산이력에 전표번호(임시 JobID) 업데이트
        // transDate는 말일(yymmdd)을 사용해야 함
        long slipIdAsLong = Long.parseLong(jobId.substring(2));
        // request.getYymmdd()는 yyyymm 형식이므로, 프론트엔드에서 전달받은 yymmdd 파라미터 사용
        // DeprCalcActionRequest에 yymmdd 필드가 있는지 확인 필요
        // 임시로 yyyymm + "01"로 처리하고, 쿼리에서 LAST_DAY 사용하거나, 프론트엔드에서 전달받은 값 사용
        String transDateLastDay = request.getYymmdd(); // 이미 "20260131" 형식으로 전달됨
        mapper.updateAssetHistorySlipId(request.getOfficeId(), request.getDvs(), transDateLastDay, slipIdAsLong);
    }

    /**
     * 전표 삭제 (P_DEL_DEPRE_SLIP 대체)
     * GL_INTERFACE에서 직접 삭제하는 방식으로 변경
     */
    public void delDepreSlip(DeprCalcActionRequest request) {
        String slipHeaderId = request.getAccSlpId();
        System.out.println("[DEBUG] delDepreSlip - slipHeaderId: " + slipHeaderId);

        if (slipHeaderId == null) {
            throw new RuntimeException("삭제할 전표 번호가 없습니다.");
        }

        // GL_INTERFACE에 해당 전표가 있는지 확인 (FA 접두사 추가)
        String jobIdWithPrefix = "FA00" + slipHeaderId;
        String foundJobId = mapper.selectGlInterfaceJobId(jobIdWithPrefix);
        System.out.println("[DEBUG] delDepreSlip - jobIdWithPrefix: " + jobIdWithPrefix);
        System.out.println("[DEBUG] delDepreSlip - foundJobId: " + foundJobId);

        if (foundJobId == null || foundJobId.isEmpty()) {
            throw new RuntimeException("삭제할 전표를 찾을 수 없습니다.");
        }

        // 1. GL_INTERFACE에서 삭제 (FA 접두사 포함된 jobId 사용)
        System.out.println("[DEBUG] delDepreSlip - Deleting from GL_INTERFACE with jobId: " + jobIdWithPrefix);
        int deletedCount = mapper.deleteGlInterface(jobIdWithPrefix);
        System.out.println("[DEBUG] delDepreSlip - Deleted rows: " + deletedCount);

        // 2. 자산이력 업데이트 (ACC_SLP_ID = NULL)
        System.out.println("[DEBUG] delDepreSlip - Updating ASSET_HISTORY with slipHeaderId: " + slipHeaderId);
        int updatedCount = mapper.updateAssetHistorySlipIdToNull(slipHeaderId);
        System.out.println("[DEBUG] delDepreSlip - Updated rows: " + updatedCount);
    }

    private LocalDate dateToLocalDate(Object dateObj) {
        if (dateObj == null)
            return null;
        if (dateObj instanceof java.sql.Date) {
            return ((java.sql.Date) dateObj).toLocalDate();
        }
        if (dateObj instanceof java.sql.Timestamp) {
            return ((java.sql.Timestamp) dateObj).toLocalDateTime().toLocalDate();
        }
        if (dateObj instanceof java.util.Date) {
            return ((java.util.Date) dateObj).toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
        }
        return null;
    }
}
