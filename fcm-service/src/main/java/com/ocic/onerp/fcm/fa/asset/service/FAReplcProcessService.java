/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessService.java (fcm-service)
 * 설명        : 고정자산 대체처리 서비스
 * 변경이력    :
 * - 2026.01.14 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.service;

import com.ocic.onerp.com.closing.dto.ClosingCheckRequest;
import com.ocic.onerp.com.closing.service.ClosingCheckService;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAFixCodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessAddAssetMasterData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessAssetSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessAutoAccCdeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessCmetcSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessDvsCdeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessInsertAssetMasterData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSaveData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSlipInterfaceData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSplitCloneData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAScodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessAssetsRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessMergeRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSaveRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSlipDtlData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSlipHderData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSlipRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessAssetHistoryResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessAssetMasterResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessCmetcResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessRowResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAScodeResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAFixCodeListResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessListResponse;
import com.ocic.onerp.fcm.fa.asset.mapper.FACommonMapper;
import com.ocic.onerp.fcm.fa.asset.mapper.FAReplcProcessMapper;
import com.ocic.onerp.fcm.fa.asset.mapper.FAScodeMapper;
import com.ocic.onerp.fcm.md.account.dto.request.AcctCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AcctCodeRegistListResponse;
import com.ocic.onerp.fcm.md.account.mapper.AcctCodeRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FAReplcProcessService {

  private final FAReplcProcessMapper fAReplcProcessMapper;
  private final FACommonMapper fACommonMapper;
  private final FAScodeMapper fAScodeMapper;
  private final AcctCodeRegistMapper acctCodeRegistMapper;
//  private final DeptInqirePopupMapper deptInqirePopupMapper;

  private final SecurityContextUtils securityContextUtils;

  private final ClosingCheckService closingCheckService;

  /**
   * 고정자산 대체처리 목록 조회
   *
   * @return 고정자산 대체처리 목록
   */
  @Transactional(readOnly = true)
  public FAReplcProcessListResponse selectFAReplcProcessList(
      FAReplcProcessSrchRequest request) {
    List<FAReplcProcessRowResponse> list = fAReplcProcessMapper.selectFAReplcProcessList(request);
    BigDecimal totalOccurAmt = fAReplcProcessMapper.selectTotalOccurAmt(request);
    return new FAReplcProcessListResponse(list, totalOccurAmt);
  }

  /**
   * 고정자산 대체처리 저장
   *
   */
  @Transactional(readOnly = true)
  public void saveFAReplcProcessList(
      FAReplcProcessSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    // 이번 트랜잭션에서 이미 조회된 항목은 다음번에 가져다 쓰도록 저장하여 불필요하게 조회를 반복하지 않음.
    HashMap<String, FAFixCodeListResponse> lsCodeMap = new HashMap<>();
    HashSet<String> fixCodeSet = new HashSet<>();
    // 기존 자산에 증감 선택시 기존 자산이 갖고 있던 부서 등이 존재하지 않으면 항상 에러. AS-IS처럼 굳이 검토하지 않음.
//    HashSet<String> acntSet = new HashSet<>();
//    HashSet<String> deptSet = new HashSet<>();
//    HashSet<String> costCodeSet = new HashSet<>();
//    HashSet<String> projectCodeSet = new HashSet<>();

    Set<BigDecimal> idSet = new HashSet<>();
    for (FAReplcProcessSaveData data : request.getList()) {
      if (!"C".equals(data.getRowStatus()) && data.getInterfaceId() != null) {
        idSet.add(data.getInterfaceId());
      }
    }

    HashSet<BigDecimal> checkCompletedSplitGroupSet = new HashSet<>();

    List<FAReplcProcessRowResponse> targetList =
        fAReplcProcessMapper.selectFAReplcProcessListByIds(idSet);
    HashMap<BigDecimal, FAReplcProcessRowResponse> targetMap = new HashMap<>(targetList.size());
    for (FAReplcProcessRowResponse target : targetList) {
      targetMap.put(target.getInterfaceId(), target);
    }

    for (FAReplcProcessSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      BigDecimal originalInterfaceId = null;
      if ("C".equals(data.getRowStatus())) {
        // 생성
        if (data.getSplitCode() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].splitCode" });
        }
        if (data.getThisSplitGroup() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].thisSplitGroup" });
        }
        originalInterfaceId = data.getThisSplitGroup();
      } else {
        // 수정(U), 삭제(D)
        if (data.getInterfaceId() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].interfaceId" });
        }
        originalInterfaceId = data.getInterfaceId();
      }

      FAReplcProcessRowResponse target = targetMap.get(originalInterfaceId);
      if (target == null) {
        // 원본 데이터를 찾을 수 없음.
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }

      if ("D".equals(data.getRowStatus())) {
        // 삭제
        BigDecimal histSeq = target.getHistSeq();
        if (histSeq == null) {
          histSeq = BigDecimal.ZERO;
        }
        BigDecimal assetHistSeq = target.getAssetHistSeq();
        if (assetHistSeq == null) {
          assetHistSeq = BigDecimal.ZERO;
        }
        if (histSeq.compareTo(assetHistSeq) < 0) {
          throw new OnerpBizException("이미 고정자산 등재 후 추가 작업이 있었습니다-history. 삭제 불가능합니다.");
        }
        if ("Y".equals(target.getIoChk())) {
          throw new OnerpBizException("이미 고정자산 등재 후 추가 작업이 있었습니다-interface. 삭제 불가능합니다.");
        }
        if (target.getAckSlipId() != null) {
          throw new OnerpBizException("이미 전표 생성이 되어서 삭제 불가능합니다.");
        }
        if (target.getMergedCode() != null) {
          throw new OnerpBizException("병합된 항목은 삭제 불가능합니다. 병합 취소 후 삭제해주세요.");
        }

        BigDecimal originInterfaceId = target.getInterfaceId();
        if (target.getSplitCode() != null) {
          originInterfaceId = new BigDecimal(target.getSplitCode());
        }
        String assetType = target.getAssetType();
        if (assetType == null) {
          assetType = "MANUAL";
        }
        BigDecimal assetsCost = target.getAssetsCost();
        if (assetsCost == null) {
          assetsCost = BigDecimal.ZERO;
        }

        if (assetType.equals("MANUAL")) {
          // 스스로 제거
          fAReplcProcessMapper.deleteFixInterfaceManual(target.getOfficeId(), target.getInterfaceId());
          // 원본(SPLIT_CODE)에 제거된 항목의 원시취득금액 합산
          fAReplcProcessMapper.updateOriginFixInterfaceInManualDelete(target.getOfficeId(), originInterfaceId, assetsCost);
        } else {
          // 스스로는 살아있고, 원본(SPLIT_CODE) 업데이트
//          fAReplcProcessMapper.updateOriginFixInterfaceInNotManualDelete(target.getOfficeId(), originInterfaceId, assetsCost);
          // MANUAL 이 아니면 삭제 불가능으로 변경
          throw new OnerpBizException("자산 종류가 MANUAL이 아닌 항목은 삭제 불가능합니다.");
        }
      } else if ("C".equals(data.getRowStatus()) || "U".equals(data.getRowStatus())) {
        if (data.getFixCategory() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].fixCategory" });
        }
        if (data.getFixCategory().equals("add_to_asset")) {
          if (data.getFixCode() == null) {
            throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].fixCode" });
          }
        }
        if (data.getScode() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].scode" });
        }
        if (data.getLcode() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].lcode" });
        }
        if (data.getDescription() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].description" });
        }

        if ("U".equals(data.getRowStatus())) {
          if (data.getInterfaceId() == null) {
            throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].interfaceId" });
          }
          if (data.getFixCode() == null) {
            throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].fixCode" });
          }
          if ("merged_asset".equals(target.getFixCategory())) {
            throw new OnerpBizException("병합된 항목은 수정 불가능합니다. 병합 취소 후 수정해주세요.");
          }
          if ("Y".equals(target.getIoChk())) {
            throw new OnerpBizException("자산 등재된 항목은 수정 불가능합니다. 등재 취소 후 수정해주세요.");
          }
        }

        if (data.getAcquisitionDate() == null) {
          data.setAcquisitionDate(request.getGlDate());
        }
        BigDecimal assetsCost = BigDecimal.ZERO;
        if (data.getAssetsCost() != null) {
          assetsCost = data.getAssetsCost();
        }
        data.setAssetsCost(assetsCost);
        if (data.getAssetsUnits() == null) {
          data.setAssetsUnits("EA");
        }
        BigDecimal invoiceQty = BigDecimal.ONE;
        if (data.getInvoiceQty() != null) {
          invoiceQty = data.getInvoiceQty();
        }
        if (invoiceQty.compareTo(BigDecimal.ZERO) == 0) {
          invoiceQty = BigDecimal.ONE;
        }
        data.setInvoiceQty(invoiceQty);

        if (data.getScode() != null) {
          FAFixCodeListResponse lsCode = lsCodeMap.get(data.getScode());
          if (lsCode == null) {
            FAFixCodeSrchRequest lsCodeSrchRequest = FAFixCodeSrchRequest.builder()
                .asOfficeId(request.getOfficeId())
                .asScode(data.getScode())
                .build();
            List<FAFixCodeListResponse> lsCodeList = fACommonMapper.selectFixScodeList(lsCodeSrchRequest);
            if (lsCodeList.isEmpty()) {
              // 입력한 분류를 찾을 수 없음
              throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
            }
            lsCode = lsCodeList.getFirst();
            lsCodeMap.put(data.getScode(), lsCode);
          }
          data.setDeprnFlag(lsCode.getLsDeprnFlag());
          data.setCostCodeChk(lsCode.getLsCostCodeChk());
          data.setGovernmentSubsidiesYn(lsCode.getIsGovernmentSubsidiesYn());
        }

        if ("add_to_asset".equals(data.getFixCategory()) && data.getFixCode() != null) {
          if (!fixCodeSet.contains(data.getFixCode())) {
            FAReplcProcessAssetSrchRequest srchRequest = new FAReplcProcessAssetSrchRequest(
                data,
                request.getOfficeId()
            );
            Long masterId = fAReplcProcessMapper.getAssetMasterId(srchRequest);
            if (masterId == null) {
              // 증감 대상인 자산을 찾을 수 없음
              throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
            }
            fixCodeSet.add(data.getFixCode());
          }
        }

        // 기존 자산에 증감 선택시 기존 자산이 갖고 있던 부서 등이 존재하지 않으면 항상 에러. AS-IS처럼 굳이 검토하지 않음.
//        if (data.getAssetDeptCd() != null) {
//          if (!deptSet.contains(data.getAssetDeptCd())) {
//            DeptInqirePopupSrchRequest srchRequest = DeptInqirePopupSrchRequest.builder()
//                .asOfficeId(request.getOfficeId())
//                .asDeptCde(data.getAssetDeptCd())
//                .build();
//            List<DeptInqirePopupListResponse> deptList = deptInqirePopupMapper.selectDeptInqirePopupList(srchRequest);
//            if (deptList.size() != 1) {
//              // 입력한 귀속부서를 찾을 수 없음
//              throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
//            }
//            deptSet.add(data.getAssetDeptCd());
//          }
//        }
//        if (data.getCstCde() != null) {
//          if (!costCodeSet.contains(data.getCstCde())) {
//            Long count = faCommonMapper.selectCountCostCode(request.getOfficeId(), data.getCstCde());
//            if (count == null || count == 0L) {
//              // 입력한 공정코드를 찾을 수 없음
//              throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
//            }
//            costCodeSet.add(data.getCstCde());
//          }
//        }
//        if (data.getProjectCode() != null) {
//          if (!projectCodeSet.contains(data.getProjectCode())) {
//            Long count = faCommonMapper.selectCountProject(request.getOfficeId(), request.getOrgId(), data.getProjectCode());
//            if (count == null || count == 0L) {
//              // 입력한 프로젝트를 찾을 수 없음
//              throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
//            }
//            projectCodeSet.add(data.getProjectCode());
//          }
//        }
//        if (data.getInvoiceAccount() != null) {
//          if (!acntSet.contains(data.getInvoiceAccount())) {
//            Long count = faCommonMapper.selectCountAccount(request.getOfficeId(), data.getInvoiceAccount());
//            if (count == null || count == 0L) {
//              // 입력한 INVOICE 계정을 찾을 수 없음
//              throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
//            }
//            acntSet.add(data.getInvoiceAccount());
//          }
//        }
        // 화면에서 변동하지 않는 데이터...
//        if (data.getExpenseAccount() != null) {
//          if (!acntSet.contains(data.getExpenseAccount())) {
//            Long count = faCommonMapper.selectCountAccount(request.getOfficeId(), data.getExpenseAccount());
//            if (count == null || count == 0L) {
//              // 입력한 대체계정을 찾을 수 없음
//              throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
//            }
//            acntSet.add(data.getExpenseAccount());
//          }
//        }

        if ("C".equals(data.getRowStatus())) {
          BigDecimal thisSplitGroup = data.getThisSplitGroup();
          if (!checkCompletedSplitGroupSet.contains(thisSplitGroup)) {
            BigDecimal sum = BigDecimal.ZERO;
            for (FAReplcProcessSaveData groupData : request.getList()) {
              if ("D".equals(groupData.getRowStatus())) {
                continue;
              }
              if (!thisSplitGroup.equals(groupData.getThisSplitGroup())) {
                continue;
              }
              sum = sum.add(groupData.getAssetsCost());
            }
            BigDecimal validSum = target.getAssetsCost();
            if (validSum == null) {
              validSum = BigDecimal.ZERO;
            }
            if (sum.compareTo(validSum) != 0) {
              throw new OnerpBizException("분할 대상들의 원시취득금액 합이 원본의 원 발생금액과 같지 않음.");
            }

            checkCompletedSplitGroupSet.add(thisSplitGroup);
          }

          FAReplcProcessSplitCloneData cloneData = new FAReplcProcessSplitCloneData(
              data,
              target,
              currentUser,
              publicIp
          );
          fAReplcProcessMapper.insertFixInterfaceBySplitClone(cloneData);
        } else if ("U".equals(data.getRowStatus())) {
          fAReplcProcessMapper.updateFixInterface(data);
        }
      }
    }
    return;
  }

  /**
   * 고정자산 대체처리 병합 생성/취소
   *
   */
  @Transactional(readOnly = false)
  public void proceedMergeFAReplcProcess(
      FAReplcProcessMergeRequest request,
      HttpServletRequest httpServletRequest) {

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    if ("C".equals(request.getStatus())) {
      // C: 병합생성
      Set<BigDecimal> idSet = new HashSet<>(request.getIdList());
      List<FAReplcProcessRowResponse> targetList =
          fAReplcProcessMapper.selectFAReplcProcessListByIds(idSet);
      BigDecimal bossId = new BigDecimal(request.getMergedCode());
      BigDecimal sumOfAssetsCost = BigDecimal.ZERO;

      // 기존 병합 그룹 존재하는지 조회
      FAReplcProcessSrchRequest srchRequest = FAReplcProcessSrchRequest.builder()
          .asOrgId(request.getOrgId())
          .asMergedCode(request.getMergedCode())
          .build();
      List<FAReplcProcessRowResponse> mergedList = fAReplcProcessMapper.selectFAReplcProcessList(srchRequest);

      FAReplcProcessRowResponse bossRow = null;
      for (FAReplcProcessRowResponse target : targetList) {
        if ("Y".equals(target.getIoChk())) {
          throw new OnerpBizException("이미 자산 등재된 그룹은 병합할 수 없습니다.");
        }
        if (target.getMergedCode() != null) {
          throw new OnerpBizException("이미 병합된 항목입니다.");
        }
        if (target.getSplitCode() != null) {
          throw new OnerpBizException("분할된 항목은 병합할 수 없습니다.");
        }
        if (target.getAcquisitionDate() == null) {
          throw new OnerpBizException("병합할 항목들은 취득일자가 존재해야 합니다.");
        }
        if (bossId.equals(target.getInterfaceId())) {
          bossRow = target;
        }
        sumOfAssetsCost = sumOfAssetsCost.add(target.getAssetsCost());
      }

      // 기존 병합에 항목 추가인 경우
      if (!mergedList.isEmpty()) {
        for (FAReplcProcessRowResponse merged : mergedList) {
          if ("Y".equals(merged.getIoChk())) {
            throw new OnerpBizException("이미 자산 등재된 그룹은 병합할 수 없습니다.");
          }
          if (bossId.equals(merged.getInterfaceId())) {
            bossRow = merged;
            sumOfAssetsCost = sumOfAssetsCost.add(merged.getAssetsCost());
          }
        }
      }

      if (bossRow == null) {
        // 선택한 병합 대상(그룹 대표)을 찾을 수 없음.
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }

      ArrayList<FAReplcProcessSaveData> saveDataList = new ArrayList<>(targetList.size() + 1);

      for (FAReplcProcessRowResponse target : targetList) {
        FAReplcProcessSaveData saveData = FAReplcProcessSaveData.builder()
            .interfaceId(target.getInterfaceId())
            .mergedCode(request.getMergedCode())
            .fixCategory(target.getFixCategory())
            .assetsCost(target.getAssetsCost())
            .lastUpdatedBy(currentUser)
            .terminalId(publicIp)
            .build();
        if (bossId.equals(target.getInterfaceId())) {
          saveData.setAssetsCost(sumOfAssetsCost);
        } else {
          saveData.setAssetsCost(BigDecimal.ZERO);
          saveData.setFixCategory("merged_asset");
        }
        saveDataList.add(saveData);
      }

      // 기존 병합에 항목 추가인 경우
      if (!mergedList.isEmpty()) {
        FAReplcProcessSaveData saveData = FAReplcProcessSaveData.builder()
            .interfaceId(bossRow.getInterfaceId())
            .mergedCode(request.getMergedCode())
            .fixCategory(bossRow.getFixCategory())
            .assetsCost(sumOfAssetsCost)
            .lastUpdatedBy(currentUser)
            .terminalId(publicIp)
            .build();
        saveDataList.add(saveData);
      }

      for (FAReplcProcessSaveData saveData : saveDataList) {
        // 병합 생성 저장
        fAReplcProcessMapper.mergeFixInterface(saveData);
      }
    } else {
      // D: 병합취소
      FAReplcProcessSrchRequest srchRequest = FAReplcProcessSrchRequest.builder()
          .asOrgId(request.getOrgId())
          .asMergedCode(request.getMergedCode())
          .build();
      List<FAReplcProcessRowResponse> mergedList = fAReplcProcessMapper.selectFAReplcProcessList(srchRequest);
      HashSet<BigDecimal> idSet = new HashSet<>(request.getIdList());
      BigDecimal sum = BigDecimal.ZERO;
      FAReplcProcessRowResponse bossMerged = null;
      FAReplcProcessSaveData bossSaveData = null;
      ArrayList<FAReplcProcessSaveData> saveDataList = new ArrayList<>(mergedList.size());

      for (FAReplcProcessRowResponse merged : mergedList) {
        if ("Y".equals(merged.getIoChk())) {
          throw new OnerpBizException("이미 자산 등재된 그룹은 병합 취소할 수 없습니다.");
        }
        if (merged.getInterfaceId().toPlainString().equals(request.getMergedCode())) {
          bossMerged = merged;
        }
        if (!idSet.contains(merged.getInterfaceId())) {
          continue;
        }
        FAReplcProcessSaveData saveData = FAReplcProcessSaveData.builder()
            .interfaceId(merged.getInterfaceId())
            .mergedCode(null)
            .fixCategory(merged.getFixCategory())
            .assetsCost(merged.getPayablesCost())
            .lastUpdatedBy(currentUser)
            .terminalId(publicIp)
            .build();
        sum = sum.add(saveData.getAssetsCost());
        if ("merged_asset".equals(saveData.getFixCategory())) {
          saveData.setFixCategory("new_asset");
        }
        if (merged.getInterfaceId().toPlainString().equals(request.getMergedCode())) {
          bossSaveData = saveData;
        }
        saveDataList.add(saveData);
      }

      if (bossMerged == null) {
        throw new OnerpBizException("병합 취소하려는 그룹의 병합 주체를 찾을 수 없습니다.");
      }
      if (bossSaveData == null) {
        // 요청 중 해체 대상에 병합주체가 없는 상태.
        if ((saveDataList.size() + 1) == mergedList.size()) {
          // 병합주체를 제외하고 모두가 해체된 상태. 병합 그룹이 의미없으므로 병합 주체도 해체함.
          FAReplcProcessSaveData saveData = FAReplcProcessSaveData.builder()
              .interfaceId(bossMerged.getInterfaceId())
              .mergedCode(null)
              .fixCategory(bossMerged.getFixCategory())
              .assetsCost(bossMerged.getPayablesCost())
              .lastUpdatedBy(currentUser)
              .terminalId(publicIp)
              .build();
          saveDataList.add(saveData);
        } else {
          // 병합주체를 포함하여 1 개 이상 더 남아서 병합 그룹에 2개 이상 남음. (아직 병합 그룹이 유효함)
          FAReplcProcessSaveData saveData = FAReplcProcessSaveData.builder()
              .interfaceId(bossMerged.getInterfaceId())
              .mergedCode(bossMerged.getMergedCode())
              .fixCategory(bossMerged.getFixCategory())
              .assetsCost(bossMerged.getAssetsCost().subtract(sum))
              .lastUpdatedBy(currentUser)
              .terminalId(publicIp)
              .build();
          saveDataList.add(saveData);
        }
      } else {
        // 요청 중 해체 대상에 병합주체가 포함된 상태.
        if (saveDataList.size() == mergedList.size()) {
          // 병합주체를 포함하여 모두가 해체된 것.
        } else {
          throw new OnerpBizException("병합 주체의 병합을 취소하려면 모든 항목들이 취소되어야 합니다.");
        }
      }

      // 병합 취소 저장
      for (FAReplcProcessSaveData saveData : saveDataList) {
        fAReplcProcessMapper.mergeFixInterface(saveData);
      }
    }
    return;
  }

  /**
   * 고정자산 대체처리 자산 등재/취소
   *
   */
  @Transactional(readOnly = false)
  public void proceedAssetsFAReplcProcess(
      FAReplcProcessAssetsRequest request,
      HttpServletRequest httpServletRequest) {
    List<FAReplcProcessRowResponse> list =
        fAReplcProcessMapper.selectFAReplcProcessListByIds(request.getIdList());
    if ("C".equals(request.getStatus())) {
      registAssets(request, httpServletRequest, list);
    } else if ("D".equals(request.getStatus())) {
      cancelAssets(request, httpServletRequest, list);
    }
    return;
  }

  /**
   * 고정자산 대체처리 전표 생성/삭제
   *
   */
  @Transactional(readOnly = false)
  public void proceedSlipFAReplcProcess(
      FAReplcProcessSlipRequest request,
      HttpServletRequest httpServletRequest) {
    List<FAReplcProcessRowResponse> list =
        fAReplcProcessMapper.selectFAReplcProcessListByIds(request.getIdList());
    checkClosing(request, list);

    if ("C".equals(request.getStatus())) {
      createSlip(list, httpServletRequest);
    } else if ("D".equals(request.getStatus())) {
      deleteSlip(list, httpServletRequest);
    }

    return;
  }

  private void registAssets(FAReplcProcessAssetsRequest request,
      HttpServletRequest httpServletRequest,
      Collection<FAReplcProcessRowResponse> list) {

    String basicIsoDateStringGlDate = request.getGlDate().replaceAll("-", "");
    ClosingCheckRequest closingCheckRequest = ClosingCheckRequest.builder()
        .officeId(request.getOfficeId())
        .module("FA")
        .glDate(basicIsoDateStringGlDate)
        .build();
    closingCheckService.checkClosingStatus(closingCheckRequest);

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    for (FAReplcProcessRowResponse data : list) {
      if ("Y".equals(data.getIoChk())) {
        throw new OnerpBizException("이미 자산 등재되어 있습니다.");
      }

      String scode = data.getScode();
      if (scode == null) {
        throw new OnerpBizException("자산분류코드는 필수 입력 항목입니다.");
      }
      String lcode = data.getLcode();
      if (lcode == null) {
        throw new OnerpBizException("자산대분류코드는 필수 입력 항목입니다.");
      }

      FAFixCodeSrchRequest fixCodeSrchRequest = FAFixCodeSrchRequest.builder()
          .asOfficeId(data.getOfficeId())
          .asScode(scode)
          .asLcode(lcode)
          .build();
      List<FAFixCodeListResponse> sCodeList = fACommonMapper.selectFixScodeList(fixCodeSrchRequest);
      if (sCodeList.size() != 1) {
        throw new OnerpBizException(ErrorCode.MEMBER_NOT_FOUND);
      }
      FAFixCodeListResponse lsCode = sCodeList.getFirst();

      if ("Y".equals(lsCode.getLsCostCodeChk())) {
        if (data.getCstCde() == null) {
          throw new OnerpBizException("해당 자산분류코드는 공정코드가 필수 항목입니다.");
        }
      }

      BigDecimal salvageValue = BigDecimal.ZERO;
      String governmentSubsidiesYn = lsCode.getIsGovernmentSubsidiesYn();
      if (!"Y".equals(governmentSubsidiesYn)) {
        // Y면 0원으로.
        String stringDefaultSalvageValue = fAReplcProcessMapper.getDefaultSalvageValue(data.getOfficeId());
        BigDecimal defaultSalvageValue = BigDecimal.ZERO;
        if (stringDefaultSalvageValue != null) {
          defaultSalvageValue = new BigDecimal(stringDefaultSalvageValue);
        }
        salvageValue = defaultSalvageValue;
      }

      String officeId = data.getOfficeId();
      String fixCode = data.getFixCode();
      String fixNumber = data.getFixNumber();
      String fixCategory = data.getFixCategory();
      if (fixCategory == null) {
        // 취득(new_asset)
        fixCategory = "new_asset";
      }

      if (fixCategory.equals("merged_asset")) {
        throw new OnerpBizException("병합(merged_asset)은 자산 등재 대상이 아닙니다.");
      }

      if (fixCode == null && fixNumber == null) {
        throw new OnerpBizException("자산코드는 필수 항목입니다.");
      }
      if (fixCode != null && fixNumber != null && !fixCode.equals(fixNumber)) {
        fixCode = fixNumber;
        data.setFixCode(fixCode);
        officeId = request.getOfficeId();
      } else if (fixCode == null) {
        fixCode = fixNumber;
        data.setFixCode(fixCode);
      } else if (fixNumber == null) {
        fixNumber = fixCode;
        data.setFixNumber(fixNumber);
      }

      FAReplcProcessAssetSrchRequest assetSrchRequest =
          new FAReplcProcessAssetSrchRequest(
              data,
              officeId
          );

      Long existMasterId = fAReplcProcessMapper.getAssetMasterId(assetSrchRequest);
      if ("new_asset".equals(fixCategory)) {
        // 취득(new_asset)
        if (existMasterId != null) {
          // 이미 해당 자산코드로 자산이 등재되어 있음.
          throw new OnerpBizException("이미 해당 자산코드로 자산이 등재되어 있습니다.");
        }
      } else {
        // 증감(add_to_asset)
        if (existMasterId == null) {
          // 증감 대상인 자산 마스터를 찾을 수 없음.
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
      }

      if (data.getTDate() == null) {
        data.setTDate(LocalDate.parse(data.getAcquisitionDate(), DateTimeFormatter.ISO_LOCAL_DATE));
      }

      if (data.getAssetsUnits() == null) {
        data.setAssetsUnits("EA");
      }

      BigDecimal invoiceQty = BigDecimal.ZERO;
      if (data.getInvoiceQty() != null) {
        if (data.getInvoiceQty().compareTo(BigDecimal.ZERO) > 0) {
          invoiceQty = data.getInvoiceQty();
        }
      }
      if (invoiceQty.compareTo(BigDecimal.ZERO) == 0) {
        invoiceQty = BigDecimal.ONE;
      }

      LocalDate tDate = data.getTDate();
      LocalDate deprnStartDate = null;
      if (tDate != null) {
        deprnStartDate = LocalDate.of(tDate.getYear(), tDate.getMonth(), 1);
      }

      BigDecimal occurredAmount = data.getAssetsCost();
      if (occurredAmount == null) {
        occurredAmount = BigDecimal.ZERO;
      }
      if (occurredAmount.compareTo(BigDecimal.ZERO) == 0) {
        throw new OnerpBizException("원시취득금액이 필요합니다.");
      }

      String assetType = data.getAssetType();
      if (assetType == null) {
        assetType = "MANUAL";
      }

      String cipYn = "N";
      if (data.getInvoiceAccount() != null) {
        AcctCodeRegistSrchRequest acntSrchRequest = AcctCodeRegistSrchRequest.builder()
            .asOfficeId(officeId)
            .asAccCode(data.getInvoiceAccount())
            .build();
        List<AcctCodeRegistListResponse> invoiceAccountList = acctCodeRegistMapper
            .selectAcctCodeRegistList(acntSrchRequest);
        if (invoiceAccountList.size() == 1) {
          cipYn = invoiceAccountList.getFirst().getCipYn();
        }
      }

      String apAcctCde = data.getInvoiceAccount();

      // 건설 중인 자산이거나 매뉴얼의 경우 대변계정 - 건가_자산대체 강제 적용
      if ("Y".equals(cipYn) || "MANUAL".equals(assetType)) {
        String defaultApAcctCde = fAReplcProcessMapper.getDefaultApAcctCde(officeId);
        if (defaultApAcctCde == null) {
          defaultApAcctCde = "N";
        }
        apAcctCde = defaultApAcctCde;
      }

      String purchaseCustname = null;
      if (data.getCustNo() != null) {
        purchaseCustname = fAReplcProcessMapper.getCustName(officeId, data.getCustNo());
      }

      Long masterId = null;

      if ("new_asset".equals(fixCategory)) {
        // 취득(new_asset)
        masterId = fAReplcProcessMapper.selectAssetMasterSequenceNextVal();
        if (masterId == null) {
          // 시퀀스 값 가져오기 실패.
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }

        FAReplcProcessInsertAssetMasterData insertData = new FAReplcProcessInsertAssetMasterData(
            data,
            lsCode,
            masterId,
            officeId,
            invoiceQty,
            deprnStartDate,
            occurredAmount,
            salvageValue,
            purchaseCustname,
            apAcctCde,
            cipYn,
            currentUser,
            publicIp);
        fAReplcProcessMapper.insertAssetMaster(insertData);
      } else {
        // 증감(add_to_asset)
        FAReplcProcessAddAssetMasterData addData = new FAReplcProcessAddAssetMasterData(
            data,
            officeId,
            occurredAmount);
        fAReplcProcessMapper.addAssetMaster(addData);
      }

      Long assetHistId = fAReplcProcessMapper.selectAssetHistorySequenceNextVal();
      if (assetHistId == null) {
        // 시퀀스 값 가져오기 실패.
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }

      String transType = null;
      long seq = 0L;
      BigDecimal additionAmount = BigDecimal.ZERO;
      BigDecimal removeAmount = BigDecimal.ZERO;
      String rem = null;
      BigDecimal drAmt = occurredAmount;
      BigDecimal crAmt = BigDecimal.ZERO;
      BigDecimal remainDepreAmtH = BigDecimal.ZERO;
      BigDecimal depreciatedAmtH = BigDecimal.ZERO;
      BigDecimal accuDemageAmtH = BigDecimal.ZERO;
      BigDecimal thisYearDepreAmtH = BigDecimal.ZERO;
      BigDecimal thisBasicAmtH = BigDecimal.ZERO;
      BigDecimal assetValueH = BigDecimal.ZERO;
      BigDecimal thisYearDepreExpH = BigDecimal.ZERO;
      BigDecimal thisYearPH = BigDecimal.ZERO;
      BigDecimal thisYearMH = BigDecimal.ZERO;

      if ("add_to_asset".equals(fixCategory)) {
        // 증감(add_to_asset)

        transType = "20"; // 증감, 증액, 감액 같이 사용함
        if (occurredAmount.compareTo(BigDecimal.ZERO) < 0) {
          removeAmount = occurredAmount.abs();
          rem = String.format("%s감액(%s-%s)", data.getAcquisitionDate(), data.getFixCode(), data.getDescription());
        } else {
          additionAmount = occurredAmount;
          rem = String.format("%s증액(%s-%s)", data.getAcquisitionDate(), data.getFixCode(), data.getDescription());
        }

        FAReplcProcessAssetHistoryResponse latestHistory =
            fAReplcProcessMapper.selectLatestAssetHistory(assetSrchRequest);

        if (latestHistory != null) {
          seq = latestHistory.getSeq().longValue();
          remainDepreAmtH = latestHistory.getRemainDepreAmt();
          if (remainDepreAmtH == null) {
            remainDepreAmtH = BigDecimal.ZERO;
          }
          depreciatedAmtH = latestHistory.getDepreciatedAmt();
          if (depreciatedAmtH == null) {
            depreciatedAmtH = BigDecimal.ZERO;
          }
          accuDemageAmtH = latestHistory.getAccuDemageAmt();
          if (accuDemageAmtH == null) {
            accuDemageAmtH = BigDecimal.ZERO;
          }
          thisYearDepreAmtH = latestHistory.getThisYearDepreAmt();
          if (thisYearDepreAmtH == null) {
            thisYearDepreAmtH = BigDecimal.ZERO;
          }
          thisBasicAmtH = latestHistory.getThisBasicAmt();
          if (thisBasicAmtH == null) {
            thisBasicAmtH = BigDecimal.ZERO;
          }
          assetValueH = latestHistory.getAssetValue();
          if (assetValueH == null) {
            assetValueH = BigDecimal.ZERO;
          }
          thisYearDepreExpH = latestHistory.getThisYearDepreExp();
          if (thisYearDepreExpH == null) {
            thisYearDepreExpH = BigDecimal.ZERO;
          }
          thisYearPH = latestHistory.getThisYearP();
          if (thisYearPH == null) {
            thisYearPH = BigDecimal.ZERO;
          }
          thisYearMH = latestHistory.getThisYearM();
          if (thisYearMH == null) {
            thisYearMH = BigDecimal.ZERO;
          }

          if (latestHistory.getTransDate() != null
              && data.getTDate() != null
              && latestHistory.getTransDate().getYear() < data.getTDate().getYear()) {
            thisBasicAmtH = assetValueH;
            thisYearDepreExpH = BigDecimal.ZERO;
            thisYearDepreAmtH = BigDecimal.ZERO;
            thisYearPH = BigDecimal.ZERO;
            thisYearMH = BigDecimal.ZERO;
          }
        }

        masterId = existMasterId;

      } else {
        // 취득(new_asset)

        transType = "10"; // 10: 취득
        additionAmount = occurredAmount;
        rem = String.format("신규등록(%s-%s)", data.getFixCode(), data.getDescription());
      }

      ++seq;
      BigDecimal thisBasicAmt = thisBasicAmtH;
      BigDecimal thisYearP = thisYearPH.add(additionAmount);
      BigDecimal thisYearM = thisYearMH.add(removeAmount);
      BigDecimal thisYearDepreExp = occurredAmount.add(thisYearDepreExpH);
      BigDecimal thisYearDepreAmt = thisYearDepreAmtH;
      BigDecimal depreciatedAmt = depreciatedAmtH;
      BigDecimal remainDepreAmt = occurredAmount.add(remainDepreAmtH);
      BigDecimal accuDemageAmt = accuDemageAmtH;
      BigDecimal assetValue = occurredAmount.add(assetValueH);

      FAReplcProcessAssetHistoryResponse historyData = FAReplcProcessAssetHistoryResponse.builder()
          .officeId(officeId)
          .assetCode(fixCode)
          .seq(new BigDecimal(seq))
          .transDate(data.getTDate())
          .type(transType)
          .curr("KRW")
          .exRateType("User")
          .exRate(BigDecimal.ONE)
          .drAmtF(drAmt)
          .crAmtF(crAmt)
          .drAmt(drAmt)
          .crAmt(crAmt)
          .custno(data.getCustNo())
          .remark(rem)
          .openingBalance("N")
          .creationDate(LocalDateTime.now())
          .createdBy(currentUser)
          .lastUpdateDate(LocalDateTime.now())
          .lastUpdatedBy(currentUser)
          .accSlpId(null)
          .interfaceId(data.getInterfaceId())
          .assetHistId(new BigDecimal(assetHistId))
          .retireGainLoss(BigDecimal.ZERO)
          .masterId(new BigDecimal(masterId))
          .thisBasicAmt(thisBasicAmt)
          .thisYearP(thisYearP)
          .thisYearM(thisYearM)
          .thisPeriodP(additionAmount)
          .thisPeriodM(removeAmount)
          .thisYearDepreExp(thisYearDepreExp)
          .thisPeriodDepreAmt(BigDecimal.ZERO)
          .thisYearDepreAmt(thisYearDepreAmt)
          .depreciatedAmt(depreciatedAmt)
          .remainDepreAmt(remainDepreAmt)
          .apAcctCde(apAcctCde)
          .srcType(data.getAssetType())
          .srcId(data.getId())
          .srcKey(data.getSrcKey())
          .deptCde(data.getAssetDeptCd())
          .location(data.getLocation())
          .orgId(data.getOrgCode())
          .relHistId(null)
          .attribute1(null)
          .attribute2(null)
          .attribute3(null)
          .attribute4(null)
          .attribute5(null)
          .attribute6(null)
          .attribute7(null)
          .attribute8(null)
          .attribute9(null)
          .attribute10(null)
          .programId("FCM-SERVICE")
          .terminalId(publicIp)
          .dvs(data.getOrgCode())
          .projectCode(data.getProjectCode())
          .assetValue(assetValue)
          .accuDemageAmt(accuDemageAmt)
          .thisPeriodDemageAmt(BigDecimal.ZERO)
          .build();
      fAReplcProcessMapper.insertAssetHistory(historyData);

      FAReplcProcessData updateData = FAReplcProcessData.builder()
          .interfaceId(data.getInterfaceId())
          .fixNumber(data.getFixCode())
          .applyAmt(occurredAmount)
          .fixCategory(data.getFixCategory())
          .cstCde(data.getCstCde())
          .costCenter(data.getCstCde())
          .unitOfMeasure(data.getAssetsUnits())
          .assetsUnits(data.getAssetsUnits())
          .lifeTerm(lsCode.getLsYear())
          .expenseAccount(apAcctCde)
          .deprnFlag(lsCode.getLsDeprnFlag())
          .masterId(new BigDecimal(masterId))
          .assetHistId(new BigDecimal(assetHistId))
          .ioChk("Y")
          .histSeq(new BigDecimal(seq))
          .lastUpdatedBy(currentUser)
          .terminalId(publicIp)
          .build();
      fAReplcProcessMapper.updateAfterAssetsRegst(updateData);
    }
  }

  private void cancelAssets(FAReplcProcessAssetsRequest request,
      HttpServletRequest httpServletRequest,
      Collection<FAReplcProcessRowResponse> list) {

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    for (FAReplcProcessRowResponse data : list) {
      if (!"Y".equals(data.getIoChk())) {
        throw new OnerpBizException("자산 등재하지 않은 항목입니다.");
      }

      if ("merged_asset".equals(data.getFixCategory())) {
        throw new OnerpBizException("병합(merged_asset)은 자산 등재 취소 대상이 아닙니다.");
      }

      FAReplcProcessAssetSrchRequest assetSrchRequest =
          new FAReplcProcessAssetSrchRequest(
              data,
              data.getOfficeId()
          );
      FAReplcProcessAssetHistoryResponse latestHistory =
          fAReplcProcessMapper.selectLatestAssetHistory(assetSrchRequest);
      if (latestHistory != null && latestHistory.getSeq().compareTo(data.getHistSeq()) > 0) {
        throw new OnerpBizException("고정 자산 등재 후 추가 작업이 있었습니다. 등재 취소할 수 없습니다.");
      }

      BigDecimal ackSlipId = data.getAckSlipId();
      if (ackSlipId != null) {
        Long existGl = fAReplcProcessMapper.checkExistGl(ackSlipId);
        if (existGl > 0L) {
          // 이미 전표가 생성되었습니다!
          throw new OnerpBizException("이미 전표 생성이 완료되었습니다. 전표 삭제 후 다시 작업하세요.");
        } else {
          // 전표가 삭제되었으나 찌꺼기로 남은 데이터 제거
          fAReplcProcessMapper.updateFixInterfaceClearAckSlipId(data.getOfficeId(), ackSlipId);
        }
      }

      FAReplcProcessData updateData = FAReplcProcessData.builder()
          .interfaceId(data.getInterfaceId())
          .lastUpdatedBy(currentUser)
          .terminalId(publicIp)
          .build();
      fAReplcProcessMapper.updateAfterAssetsCncl(updateData);


      if ("new_asset".equals(data.getFixCategory())
          && BigDecimal.ONE.equals(data.getHistSeq())) {
        // 취득(new_asset)
        fAReplcProcessMapper.deleteAssetMaster(assetSrchRequest);
      } else if ("add_to_asset".equals(data.getFixCategory())) {
        // 증감(add_to_asset): 증감했던 양의 반대로 계산해주어 되돌려 줌.
        BigDecimal reversedOccurredAmount = BigDecimal.ZERO;
        if (data.getAssetsCost() != null) {
          reversedOccurredAmount = data.getAssetsCost();
        }
        reversedOccurredAmount = reversedOccurredAmount.negate();
        FAReplcProcessAddAssetMasterData addData =
            new FAReplcProcessAddAssetMasterData(
                data,
                request.getOfficeId(),
                reversedOccurredAmount
            );
        fAReplcProcessMapper.addAssetMaster(addData);
      }

      if (data.getAssetHistId() != null) {
        fAReplcProcessMapper.deleteAssetHistory(data.getAssetHistId());
      }
    }
  }

  private void createSlip(Collection<FAReplcProcessRowResponse> list,
      HttpServletRequest httpServletRequest) {

    /*
      +--------+----------- +-------------+-------+--------+--------+------------+
      | FIXSTS | 전표이체원천 | [자산STATUS] | 발생변 | 수정여부 | 전체여부 | 전표생성여부 |
      +--------+----------- +-------------+-------+--------+--------+------------+
      | 00     |            | 기초         | D     | N      | Y      | N          |
      | 10     | F02        | 취득         | D     | N      | Y      | P          |
      | 20     | F03        | 증액         | D     | N      | N      | P          |
      | 25     | F04        | 감액         | C     | N      | N      | P          |
      | 30     | F05        | 부분손상      | C     | Y      | N      | Y          |
      | 35     | F05        | 전체손상      | C     | Y      | Y      | Y          |
      | 40     | F08        | 부분폐기      | C     | Y      | Y      | N          |
      | 45     | F08        | 전쳬폐기      | C     | Y      | Y      | N          |
      | 50     | F01        | 상각         | C     | N      | N      | N          |
      | 55     | F01        | 일시상각      | C     | N      | N      | N          |
      | 60     | F07        | 부분매각      | C     | Y      | N      | Y          |
      | 65     | F07        | 전체매각      | C     | Y      | Y      | Y          |
      | 70     | F06        | 부서이동      | N     | Y      | Y      | N          |
      | 74     | F06        | 위치이동      | N     | Y      | Y      | N          |
      | 77     | F06        | 사업장이동    | N     | Y      | Y      | Y          |
      | 80     | F09        | 자산대체      | N     | Y      | Y      | N          |
      +--------+----------- +-------------+-------+--------+--------+------------+
     */

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    HashMap<FAReplcProcessCmetcSrchRequest, FAReplcProcessCmetcResponse> cmetcMap = new HashMap<>();
    HashMap<FAScodeSrchRequest, FAScodeResponse> scodeMap = new HashMap<>();
    HashMap<String, String> rpsnOfficeMap = new HashMap<>();
    HashMap<FAReplcProcessAutoAccCdeSrchRequest, String> autoAccCdeMap = new HashMap<>();
    HashMap<FAReplcProcessDvsCdeSrchRequest, String> dvsCdeMap = new HashMap<>();
    HashMap<AcctCodeRegistSrchRequest, AcctCodeRegistListResponse> acctCodeMap = new HashMap<>();
    HashMap<FAReplcProcessCmetcSrchRequest, String> autoPostYnMap = new HashMap<>();

    for (FAReplcProcessRowResponse data : list) {
      if (data.getAckSlipId() != null) {
        Long existGl = fAReplcProcessMapper.checkExistGl(data.getAckSlipId());
        if (existGl == null) {
          // 조회 쿼리 실패.
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
        if (existGl > 0L) {
          // 이미 전표가 생성되었습니다!
          throw new OnerpBizException("MSG_AC_0007", new Object[] {});
        }
      }
      if (data.getFixAccCode() != null && data.getFixAccCode().equals(data.getInvoiceAccount())) {
        throw new OnerpBizException("전표 생성 불필요한 자료입니다.");
      }
      if (data.getAssetHistId() == null) {
        throw new OnerpBizException("먼저 자산 등재해야 합니다.");
      }
      FAReplcProcessAssetHistoryResponse assetHistory =
          fAReplcProcessMapper.selectAssetHistoryOne(data.getAssetHistId());
      if (assetHistory == null) {
        // 히스토리 찾을 수 없음.
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }

      FAReplcProcessCmetcResponse cmetcSlipType = null;
      {
        FAReplcProcessCmetcSrchRequest srchRequest = new FAReplcProcessCmetcSrchRequest(
            data.getOfficeId(),
            "FIXSTS",
            assetHistory.getType()
        );
        cmetcSlipType = cmetcMap.get(srchRequest);
        if (cmetcSlipType == null) {
          cmetcSlipType = fAReplcProcessMapper.selectCmetcOne(srchRequest);
          if (cmetcSlipType == null) {
            // 기타코드 찾을 수 없음
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          cmetcMap.put(srchRequest, cmetcSlipType);
        }
      }

      String drCr = cmetcSlipType.getSegment1();
      String slipExptnSrc = cmetcSlipType.getSegment4();
      String cdeNme = cmetcSlipType.getCdeNme();
      BigDecimal amt = "D".equals(drCr) ? assetHistory.getDrAmt() : assetHistory.getCrAmt();
      BigDecimal amtF = "D".equals(drCr) ? assetHistory.getDrAmtF() : assetHistory.getCrAmtF();

      FAReplcProcessAssetMasterResponse assetMaster = fAReplcProcessMapper.selectAssetMasterOne(assetHistory.getMasterId());
      if (assetMaster == null) {
        // 자산 마스터 찾을 수 없음
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      FAScodeResponse scode = null;
      {
        FAScodeSrchRequest srchRequest = FAScodeSrchRequest.builder()
            .asOfficeId(assetMaster.getOfficeId())
            .asScode(assetMaster.getScode())
            .asLcode(assetMaster.getLcode())
            .build();
        scode = scodeMap.get(srchRequest);
        if (scode == null) {
          List<FAScodeResponse> scodeList = fAScodeMapper.selectFAScodeList(srchRequest);
          if (scodeList.size() != 1) {
            // 고정자산 분류 찾을 수 없음
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          scode = scodeList.getFirst();
          scodeMap.put(srchRequest, scode);
        }
      }

      String rpsnOffice = rpsnOfficeMap.get(assetHistory.getOfficeId());
      if (rpsnOffice == null) {
        rpsnOffice = fAReplcProcessMapper.getRpsnOffice(assetHistory.getOfficeId());
        if (rpsnOffice == null) {
          // F_GET_RPSN_OFFICE 실패
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
        rpsnOfficeMap.put(assetHistory.getOfficeId(), rpsnOffice);
      }

      String autoAccCdeGain = null;   // 유형자산처분이익
      String autoAccCdeLoss = null;   // 유형자산처분손실
      String autoAccCdeSales = null;  // 정산 미수금
      {
        FAReplcProcessAutoAccCdeSrchRequest srchRequest = new FAReplcProcessAutoAccCdeSrchRequest(
            assetHistory.getOfficeId(),
            "FA",
            "RETIRE",
            "GAIN",
            "*DEFAULT"
        );
        autoAccCdeGain = autoAccCdeMap.get(srchRequest);
        if (autoAccCdeGain == null) {
          autoAccCdeGain = fAReplcProcessMapper.getAutoAccCde(srchRequest);
          if (autoAccCdeGain == null) {
            // F_GET_AUTO_ACC_CDE 실패
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          autoAccCdeMap.put(srchRequest, autoAccCdeGain);
        }
      }
      {
        FAReplcProcessAutoAccCdeSrchRequest srchRequest = new FAReplcProcessAutoAccCdeSrchRequest(
            assetHistory.getOfficeId(),
            "FA",
            "RETIRE",
            "LOSS",
            "*DEFAULT"
        );
        autoAccCdeLoss = autoAccCdeMap.get(srchRequest);
        if (autoAccCdeLoss == null) {
          autoAccCdeLoss = fAReplcProcessMapper.getAutoAccCde(srchRequest);
          if (autoAccCdeLoss == null) {
            // F_GET_AUTO_ACC_CDE 실패
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          autoAccCdeMap.put(srchRequest, autoAccCdeLoss);
        }
      }
      {
        FAReplcProcessAutoAccCdeSrchRequest srchRequest = new FAReplcProcessAutoAccCdeSrchRequest(
            assetHistory.getOfficeId(),
            "FA",
            "RETIRE",
            "SALES",
            "*DEFAULT"
        );
        autoAccCdeSales = autoAccCdeMap.get(srchRequest);
        if (autoAccCdeSales == null) {
          autoAccCdeSales = fAReplcProcessMapper.getAutoAccCde(srchRequest);
          if (autoAccCdeSales == null) {
            // F_GET_AUTO_ACC_CDE 실패
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          autoAccCdeMap.put(srchRequest, autoAccCdeSales);
        }
      }

      FAReplcProcessCmetcResponse cmetcCipClearing = null;
      {
        FAReplcProcessCmetcSrchRequest srchRequest = new FAReplcProcessCmetcSrchRequest(
            rpsnOffice,
            "ASSETC",
            "CIP_CLEARING"
        );
        cmetcCipClearing = cmetcMap.get(srchRequest);
        if (cmetcCipClearing == null) {
          cmetcCipClearing = fAReplcProcessMapper.selectCmetcOne(srchRequest);
          if (cmetcCipClearing == null) {
            // 기타코드 찾을 수 없음
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          cmetcMap.put(srchRequest, cmetcCipClearing);
        }
      }

      String accCdeDr = null;
      String accCdeCr = null;

      if (slipExptnSrc != null) {
        switch (slipExptnSrc) {
          // 일시상각 (추가 2022-04-24)
          case "F01": {
            accCdeDr = scode.getAccCodeS();        // 상각비계정
            accCdeCr = scode.getAccCodeG();        // 상각비누계액계정
            break;
          }
          // 취득 / 증액
          case "F02", "F03": {
            accCdeDr = scode.getAccCode();         // 자산계정: 기계장치등
            accCdeCr = (assetHistory.getApAcctCde() != null)
                ? assetHistory.getApAcctCde()       // 지급계정: 미지급금등
                : cmetcCipClearing.getCdeDtl();
            break;
          }
          // 감액
          case "F04": {
            accCdeDr = (assetHistory.getApAcctCde() != null)
                ? assetHistory.getApAcctCde()       // 지급계정: 미지급금등
                : cmetcCipClearing.getCdeDtl();
            accCdeCr = scode.getAccCode();          // 자산계정: 기계장치등
            break;
          }
          // 손상
          case "F05": {
            accCdeDr = scode.getAccCodeI();         // 손상차손
            accCdeCr = scode.getAccCodeF();         // 손상차손누계액
            break;
          }
          // 이동 / 매각 / 폐기(합침)
          case "F06", "F07", "F08": {
            accCdeDr = scode.getAccCodeG();         // 상각비누계액계정
            accCdeCr = scode.getAccCode();          // 자산계정: 기계장치 등
            autoAccCdeGain = scode.getAccCodeP();   // 처분이익
            autoAccCdeLoss = scode.getAccCodeL();   // 처분손실
            break;
          }
          default: {
            break;
          }
        }
      }

      /*
        맨 위에서 FIX_INTERFACE 의 전표 여부를 확인했지만(기존 서비스),
        기존 프로시저 내부에 또 자산 히스토리의 전표 여부를 확인하여 기존 전표를 지우는 로직이 있어 그대로 구현함.

        테이블이 정규화를 만족하지 않으므로
        FIX_INTERFACE 의 전표ID 존재여부와 ASSET_HISTORY 의 전표ID 존재여부가 항상 동일할 것인지 보장할 수 없음.
       */
      if (assetHistory.getAccSlpId() != null) {
        deleteGlJournal(assetHistory.getAccSlpId(), true);
      }

      Long glInterfaceSeq = fAReplcProcessMapper.selectGlInterfaceSequenceNextVal();
      if (glInterfaceSeq == null) {
        // 시퀀스 값 얻어오기 실패
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      String jobId = String.format("FA%09d", glInterfaceSeq);

      List<FAReplcProcessSlipInterfaceData> slipList = new ArrayList<>();

      String dvsCde = null;
      {
        FAReplcProcessDvsCdeSrchRequest srchRequest = new FAReplcProcessDvsCdeSrchRequest(
            assetHistory.getOfficeId(),
            assetMaster.getDeptCde()
        );
        dvsCde = dvsCdeMap.get(srchRequest);
        if (dvsCde == null) {
          dvsCde = fAReplcProcessMapper.getDvsCde(srchRequest);
          // 없으면 null;
          if (dvsCde == null) {
            dvsCdeMap.put(srchRequest, dvsCde);
          }
        }
      }

      // 01. Setting GL Slip Header: this.generateSlipData()에서 항상 동일한 헤더를 세팅함.
      // 02. Inserting Dr.
      FAReplcProcessSlipInterfaceData slipData = this.generateSlipData(
          jobId,
          assetMaster,
          assetHistory,
          cmetcSlipType,
          slipExptnSrc,
          dvsCde,
          accCdeDr,
          "D",
          null
      );

      BigDecimal dAmount = null;
      BigDecimal dAmountFr = null;

      if ("F06".equals(slipExptnSrc)
          || "F07".equals(slipExptnSrc)
          || "F08".equals(slipExptnSrc)) {
        BigDecimal thisPeriodDepreAmt =
            (assetHistory.getThisPeriodDepreAmt() != null)
                ? assetHistory.getThisPeriodDepreAmt()
                : BigDecimal.ZERO;
        dAmount = thisPeriodDepreAmt.negate();
        dAmountFr = dAmount;
      } else {
        BigDecimal retireGainLoss =
            (assetHistory.getRetireGainLoss() != null)
                ? assetHistory.getRetireGainLoss()
                : BigDecimal.ZERO;
        dAmount = amt.add(retireGainLoss);
        dAmountFr = amtF.add(retireGainLoss);
      }
      slipData.setDAmount(dAmount);
      slipData.setDAmountFr(dAmountFr);

      this.fillMgmtNbrs(slipData, assetMaster, assetHistory, acctCodeMap, accCdeDr);
      slipList.add(slipData);

      // 02-01. 사업장 이동의 경우 상대 사업장으로 차대변경하여 전표 생성 함
      if ("F06".equals(slipExptnSrc)) {
        slipData = new FAReplcProcessSlipInterfaceData(slipData);
        slipData.setDDrCrType("C");
        slipData.setDPssnDept(assetHistory.getDeptCde());
        slipData.setDDvs(assetHistory.getDvs());      // history 이동사업장에 있는 그대로
        slipData.setDOrgId(assetHistory.getDvs());    // history 이동사업장에 있는 그대로
        slipData.setDDescription(
            String.format(
                "%s사업장이동 : %s->%s",
                assetHistory.getAssetCode(),
                assetHistory.getOrgId(),
                assetHistory.getDvs()
            )
        );
        slipList.add(slipData);
      }

      // 03. Inserting Cr.
      slipData = this.generateSlipData(
          jobId,
          assetMaster,
          assetHistory,
          cmetcSlipType,
          slipExptnSrc,
          dvsCde,
          accCdeCr,
          "C",
          slipData.getDLineNumber()
      );
      slipData.setDAmount(amt);
      slipData.setDAmountFr(amtF);

      this.fillMgmtNbrs(slipData, assetMaster, assetHistory, acctCodeMap, accCdeCr);
      slipList.add(slipData);

      // 03-01. 사업장 이동의 경우 상대 사업장으로 차대변경하여 전표 생성 함
      if ("F06".equals(slipExptnSrc)) {
        slipData = new FAReplcProcessSlipInterfaceData(slipData);
        slipData.setDDrCrType("D");
        slipData.setDPssnDept(assetHistory.getDeptCde());
        slipData.setDDvs(assetHistory.getDvs());      // history 이동사업장에 있는 그대로
        slipData.setDOrgId(assetHistory.getDvs());    // history 이동사업장에 있는 그대로
        slipData.setDDescription(
            String.format(
                "%s사업장이동 : %s->%s",
                assetHistory.getAssetCode(),
                assetHistory.getOrgId(),
                assetHistory.getDvs()
            )
        );
        slipList.add(slipData);
      }

      // 04. 유형자산처분(폐기) 손실/이익
      BigDecimal retireGainLoss =
          (assetHistory.getRetireGainLoss() != null)
              ? assetHistory.getRetireGainLoss()
              : BigDecimal.ZERO;
      if (retireGainLoss.compareTo(BigDecimal.ZERO) != 0
          && ("F07".equals(slipExptnSrc) || "F08".equals(slipExptnSrc))) {
        // 유형자산처분/폐기 손실 (isLoss) vs 유형자산처분이익 (!isLoss)
        boolean isLoss = (retireGainLoss.compareTo(BigDecimal.ZERO) < 0);
        String accCdeGainLoss = isLoss ? autoAccCdeLoss : autoAccCdeGain;
        if ("F08".equals(slipExptnSrc)) {
          // 폐기(F08)일경우 폐기손실 계정
          accCdeGainLoss = scode.getAccCodeQ();
        }

        slipData = this.generateSlipData(
            jobId,
            assetMaster,
            assetHistory,
            cmetcSlipType,
            slipExptnSrc,
            dvsCde,
            accCdeGainLoss,
            isLoss ? "D" : "C",
            slipData.getDLineNumber()
        );
        BigDecimal amtAbs = retireGainLoss.abs();
        slipData.setDAmount(amtAbs);
        slipData.setDAmountFr(amtAbs);
        slipData.setDDescription(String.format("%s 유형자산처분", assetHistory.getAssetCode()));

        this.fillMgmtNbrs(slipData, assetMaster, assetHistory, acctCodeMap, accCdeGainLoss);
        slipList.add(slipData);
      }

      // 05. 매각시 정산미수금라인 만들고 전표라인 생성하기 From
      BigDecimal salesAmt =
          (assetHistory.getSalesAmt() != null)
              ? assetHistory.getSalesAmt()
              : BigDecimal.ZERO;
      BigDecimal salesAmtF =
          (assetHistory.getSalesAmtF() != null)
              ? assetHistory.getSalesAmtF()
              : BigDecimal.ZERO;
      if ("F07".equals(slipExptnSrc)
          && (salesAmt.compareTo(BigDecimal.ZERO) != 0 || salesAmtF.compareTo(BigDecimal.ZERO) != 0)) {
        slipData = this.generateSlipData(
            jobId,
            assetMaster,
            assetHistory,
            cmetcSlipType,
            slipExptnSrc,
            dvsCde,
            autoAccCdeSales,    // 정산미수금
            "D",
            slipData.getDLineNumber()
        );
        slipData.setDAmount(salesAmt.abs());
        slipData.setDAmountFr(salesAmtF.abs());
        slipData.setDDescription(String.format("%s 정산미수금", assetHistory.getAssetCode()));

        this.fillMgmtNbrs(slipData, assetMaster, assetHistory, acctCodeMap, autoAccCdeSales);
        slipList.add(slipData);
      }

      // 06. 당월손누환입액
      /*
        is_type = '60'  or is_type = '40' or is_type = '77' THEN
        매각, 폐기, 사업장간 이동<--이 유형은 누계액에서 (-)처리 함
       */
      BigDecimal damageAmt =
          (assetHistory.getThisPeriodDemageAmt() != null)
              ? assetHistory.getThisPeriodDemageAmt()
              : BigDecimal.ZERO;
      if (damageAmt.compareTo(BigDecimal.ZERO) != 0
          && ("F06".equals(slipExptnSrc) || "F07".equals(slipExptnSrc) || "F08".equals(slipExptnSrc))) {
        String accCdeF = scode.getAccCodeF();
        if (accCdeF != null) {
          slipData = this.generateSlipData(
              jobId,
              assetMaster,
              assetHistory,
              cmetcSlipType,
              slipExptnSrc,
              dvsCde,
              accCdeF,      // 손상차손누계액계정
              "D",
              slipData.getDLineNumber()
          );
          BigDecimal amtNegate = damageAmt.negate();
          slipData.setDAmount(amtNegate);
          slipData.setDAmountFr(amtNegate);
          slipData.setDDescription(String.format("%s 손상차손누계액계정", assetHistory.getAssetCode()));

          this.fillMgmtNbrs(slipData, assetMaster, assetHistory, acctCodeMap, accCdeF);
          slipList.add(slipData);

          // 06-01. 사업장 이동의 경우 상대 사업장으로 차대변경하여 전표 생성 함
          if ("F06".equals(slipExptnSrc)) {
            slipData = new FAReplcProcessSlipInterfaceData(slipData);
            slipData.setDDrCrType("C");
            slipData.setDPssnDept(assetHistory.getDeptCde());
            slipData.setDDvs(assetHistory.getDvs());
            slipData.setDOrgId(assetHistory.getDvs());
            slipData.setDDescription(
                String.format(
                    "%s사업장이동 : %s->%s",
                    assetHistory.getAssetCode(),
                    assetHistory.getOrgId(),
                    assetHistory.getDvs()
                )
            );
            slipList.add(slipData);
          }
        }
      }

      if (!slipList.isEmpty()) {
        FAReplcProcessSlipInterfaceData slipFirst = slipList.getFirst();

        BigDecimal sumDr = BigDecimal.ZERO;
        BigDecimal sumCr = BigDecimal.ZERO;
        {
          for (FAReplcProcessSlipInterfaceData slip : slipList) {
            BigDecimal thisAmt = (slip.getDAmount() != null) ? slip.getDAmount() : BigDecimal.ZERO;
            if ("D".equals(slip.getDDrCrType())) {
              sumDr = sumDr.add(thisAmt);
            } else {
              sumCr = sumCr.add(thisAmt);
            }
          }
          if (sumDr.compareTo(sumCr) != 0) {
            throw new OnerpBizException("Debit and Credit amounts do not match.");
          }
        }

        String autoPostYn = null;
        {
          FAReplcProcessCmetcSrchRequest srchRequest = new FAReplcProcessCmetcSrchRequest(
              slipFirst.getHBltOfficeId(),
              "SLPORG",
              slipFirst.getHSlipSrc()
          );
          autoPostYn = autoPostYnMap.get(srchRequest);
          if (autoPostYn == null) {
            FAReplcProcessCmetcResponse cmetc = fAReplcProcessMapper.selectCmetcOne(srchRequest);
            if (cmetc != null) {
              autoPostYn = cmetc.getSegment3();
            }
            if (autoPostYn == null) {
              autoPostYn = "N";
            }
            autoPostYnMap.put(srchRequest, autoPostYn);
          }
        }

        String basicIsoDateStringGBltDateAckSlp = slipFirst.getHBltDateAckSlp().format(DateTimeFormatter.BASIC_ISO_DATE);
        Long longSerAckSlp = fAReplcProcessMapper.getGlSlipNextSer(basicIsoDateStringGBltDateAckSlp);
        if (longSerAckSlp == null) {
          // 시퀀스 값 얻어오기 실패
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
        BigDecimal serAckSlp = new BigDecimal(longSerAckSlp);
        Long slipHeaderSequence = fAReplcProcessMapper.selectAcackslphSequnceNextVal();
        if (slipHeaderSequence == null) {
          // 시퀀스 값 얻어오기 실패
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
        BigDecimal slpHeaderId = new BigDecimal(slipHeaderSequence);

        // 전표 헤더 생성
        FAReplcProcessSlipHderData slipHderData = new FAReplcProcessSlipHderData(
            slipFirst,
            slpHeaderId,
            basicIsoDateStringGBltDateAckSlp,
            serAckSlp,
            sumDr,
            new BigDecimal(slipList.size()),
            autoPostYn,
            currentUser,
            publicIp
        );
        fAReplcProcessMapper.insertSlipHeader(slipHderData);

        for (FAReplcProcessSlipInterfaceData slipInterface : slipList) {
          // 전표 상세 생성
          FAReplcProcessSlipDtlData slipDtlData = new FAReplcProcessSlipDtlData(
              slipInterface,
              slpHeaderId,
              basicIsoDateStringGBltDateAckSlp,
              serAckSlp,
              currentUser,
              publicIp
          );
          fAReplcProcessMapper.insertSlipDetail(slipDtlData);

          /*
            GL인터페이스 생성: 중간 테이블을 경유하지 않고 Java Service 만으로 구현했지만,
            기존 동작과 동일하게 중간 테이블에 데이터 넣어줌.
           */
          slipInterface.setStatus("PROCESSED");
          slipInterface.setLastUpdatedBy(currentUser);
          slipInterface.setTerminalId(publicIp);
          fAReplcProcessMapper.insertGlInterface(slipInterface);
        }

        // 히스토리 업데이트
        fAReplcProcessMapper.updateAssetHistoryAccSlpId(
            assetHistory.getAssetHistId(),
            slpHeaderId
        );

        // 자산 업데이트
        fAReplcProcessMapper.updateFixInterfaceAckSlpId(
            data.getInterfaceId(),
            slpHeaderId
        );
      }
    }
    return;
  }

  private void checkClosing(FAReplcProcessSlipRequest request,
      Collection<FAReplcProcessRowResponse> list) {
    for (FAReplcProcessRowResponse data : list) {
      LocalDate tDate = data.getTDate();
      if (tDate == null) {
        throw new OnerpBizException("입출고일자가 존재하지 않습니다.", new Object[] {});
      }
      String basicIsoDateStringTDate = tDate.format(DateTimeFormatter.BASIC_ISO_DATE);
      ClosingCheckRequest closingCheckRequest = ClosingCheckRequest.builder()
          .officeId(request.getOfficeId())
          .module("FA")
          .glDate(basicIsoDateStringTDate)
          .build();
      closingCheckService.checkClosingStatus(closingCheckRequest);
    }
    return;
  }

  private void deleteGlJournal(BigDecimal slpHeaderId, boolean checkPosted) {
    if (checkPosted) {
      Long countPostedSlip = fAReplcProcessMapper.selectCountPostedSlip(slpHeaderId);
      if (countPostedSlip == null) {
        // 카운트 쿼리 실패
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      if (countPostedSlip > 0) {
        // 해당 회계전표가 전기되었습니다. 삭제불가합니다!
        throw new OnerpBizException("MSG_CM_1562");
      }
    }
    fAReplcProcessMapper.deleteSlipDetail(slpHeaderId);
    fAReplcProcessMapper.deleteSlipHeader(slpHeaderId);
    return;
  }

  private FAReplcProcessSlipInterfaceData generateSlipData(
      String jobId,
      FAReplcProcessAssetMasterResponse assetMaster,
      FAReplcProcessAssetHistoryResponse assetHistory,
      FAReplcProcessCmetcResponse cmetcSlipType,
      String slipExptnSrc,
      String dvsCde,
      String dAccountCode,
      String drCrType,
      BigDecimal prevDLineNumber) {
    FAReplcProcessSlipInterfaceData slipData = FAReplcProcessSlipInterfaceData.builder()
        // 헤더(h) 세팅
        .jobId(jobId)
        .hBltOfficeId(assetMaster.getOfficeId())
        .hBltDeptAckSlp("MSD")
        .hBltDateAckSlp(assetHistory.getTransDate())
        .hMakeDept(assetMaster.getDeptCde())
        .hSlipType("F")
        .hSlipSrc(slipExptnSrc)
        .hOrgId(assetHistory.getOrgId())
        .hSourceTable("ACCT.ASSET_HISTORY")
        .hKeyFieldNames("ASSET_HIST_ID")
        .hKeyDataType("NUMBER")
        .hKeyValue(assetHistory.getAssetHistId().toPlainString())
        .hReference1(assetHistory.getAssetHistId().toPlainString())
        .hCurrUnit(assetHistory.getCurr())
        .hDescription(
            (assetHistory.getRemark() != null)
                ? assetHistory.getRemark()
                : String.format("%s : %s", cmetcSlipType.getCdeNme(), assetMaster.getAssetCode())
        )
        .status("NEW")
        .userId(assetHistory.getLastUpdatedBy())
        // 상세(d) 세팅
        .dGlDate(assetHistory.getTransDate())
        .dDrCrType(drCrType)
        .dCurr("KRW")
        .dExchgRate(BigDecimal.ONE)
        .dExRateType("User")
        .dLineNumber(
            (prevDLineNumber != null)
                ? prevDLineNumber.add(BigDecimal.ONE)
                : BigDecimal.ONE
        )
        .dPssnDept(assetMaster.getDeptCde())
        .dDvs(dvsCde)
        .dOrgId(assetHistory.getOrgId())
        .dAccMgmtNbr3(
            (assetHistory.getCustno() != null)
                ? assetHistory.getCustno()
                : assetMaster.getPurchaseCustno()
        )
        .dDescription(assetHistory.getRemark())
        .dFromSource("ACCT.ASSET_HISTORY")
        .dSourceId(assetHistory.getAssetHistId())
        .dAccountCode(dAccountCode)
        .build();
    return slipData;
  }

  private void fillMgmtNbrs(
      FAReplcProcessSlipInterfaceData slipData,
      FAReplcProcessAssetMasterResponse assetMaster,
      FAReplcProcessAssetHistoryResponse assetHistory,
      HashMap<AcctCodeRegistSrchRequest, AcctCodeRegistListResponse> acctCodeMap,
      String accCode
  ) {
    AcctCodeRegistListResponse acctCode = null;
    {
      AcctCodeRegistSrchRequest srchRequest = AcctCodeRegistSrchRequest.builder()
          .asOfficeId(assetHistory.getOfficeId())
          .exactAccCode(accCode)
          .build();
      acctCode = acctCodeMap.get(srchRequest);
      if (acctCode == null) {
        List<AcctCodeRegistListResponse> acctCodeList = acctCodeRegistMapper.selectAcctCodeRegistList(srchRequest);
        if (acctCodeList.size() != 1) {
          return;
        }
        acctCode = acctCodeList.getFirst();
        acctCodeMap.put(srchRequest, acctCode);
      }
    }
    if (acctCode == null) {
      return;
    }

    slipData.setDAccMgmtNbr1Type(acctCode.getAccMgmtNbr1Type());
    slipData.setDAccMgmtNbr2Type(acctCode.getAccMgmtNbr2Type());

    if (!"2".equals(acctCode.getAccMgmtNbr1Opt())) {
      if ("01".equals(acctCode.getAccMgmtNbr1Type())) {
        slipData.setDAccMgmtNbr1(null);
      } else if ("03".equals(acctCode.getAccMgmtNbr1Type())) {
        slipData.setDAccMgmtNbr1(
            (assetHistory.getCustno() != null)
                ? assetHistory.getCustno()
                : assetMaster.getPurchaseCustno()
        );
      } else if ("05".equals(acctCode.getAccMgmtNbr1Type())) {
        String projectCode =
            (assetHistory.getProjectCode() != null)
                ? assetHistory.getProjectCode()
                : "00001";
        slipData.setDAccMgmtNbr1(projectCode);
        slipData.setDProjectCode(projectCode);
      } else {
        slipData.setDProjectCode(null);
      }
    }

    if (!"2".equals(acctCode.getAccMgmtNbr2Opt())) {
      if ("06".equals(acctCode.getAccMgmtNbr2Type())
          || "16".equals(acctCode.getAccMgmtNbr2Type())) {
        slipData.setDAccMgmtNbr2(null);
      }
    }

    slipData.setDAccMgmtNbr3(
        (assetHistory.getCustno() != null)
            ? assetHistory.getCustno()
            : assetMaster.getPurchaseCustno()
    );

    if ("1".equals(acctCode.getOccurDateOpt())) {
      slipData.setDOccurDate(assetHistory.getTransDate());
    }
    if ("1".equals(acctCode.getMaturDateOpt())) {
      slipData.setDMaturDate(assetHistory.getTransDate());
    }
    if ("1".equals(acctCode.getCstCdeOpt())) {
      slipData.setDCstCde(assetMaster.getCstCde());
    }
    // 품목군 추가 (2023-03-15)
    if (!"2".equals(acctCode.getFinGdsGrpOpt())) {
      slipData.setDFinGdsGrpCde(assetHistory.getAttribute4());
    } else {
      slipData.setDFinGdsGrpCde(null);
    }

    return;
  }

  private void deleteSlip(Collection<FAReplcProcessRowResponse> list,
      HttpServletRequest httpServletRequest) {

    // 전표ID가 NULL화 되는 FIX_INTERFACE 나 ASSET_HISTORY 에 수정자 및 시각 기록하지 않음.
//    String currentUser = getCurrentUser();
//    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    HashMap<FAReplcProcessCmetcSrchRequest, String> autoPostYnMap = new HashMap<>();

    for (FAReplcProcessRowResponse data : list) {
      if (data.getAckSlipId() == null) {
        // 전표가 생성되지 않은 자료입니다.
        throw new OnerpBizException("MSG_CM_1695", new Object[] {});
      }
      /*
        아래 삭제 프로시저의 구현체인 deleteGlJournal에서는
        autoPost 여부를 확인하여 자동 포스팅 전표는 전기 되었더라도 삭제하지만,
        AS-IS 서비스단 앞쪽에서는 자동 포스팅 여부와 상관없이 전기 되었다면 무조건 삭제 거부하는 중...
       */
      if ("Y".equals(data.getPostYn())) {
        // 해당 회계전표가 전기되었습니다. 삭제불가합니다!
        throw new OnerpBizException("MSG_CM_1562");
      }

      String autoPostYn = null;
      {
        FAReplcProcessCmetcSrchRequest srchRequest = new FAReplcProcessCmetcSrchRequest(
            data.getOfficeId(),
            "SLPORG",
            "P"
        );
        autoPostYn = autoPostYnMap.get(srchRequest);
        if (autoPostYn == null) {
          FAReplcProcessCmetcResponse cmetc = fAReplcProcessMapper.selectCmetcOne(srchRequest);
          if (cmetc != null) {
            autoPostYn = cmetc.getSegment3();
          }
          if (autoPostYn == null) {
            autoPostYn = "N";
          }
          autoPostYnMap.put(srchRequest, autoPostYn);
        }
      }

      /*
        Auto Posting 자료면 전기 여부 확인하지 않고 삭제 진행. 그렇지 않으면 전기 여부 확인 후 삭제.
        그러나 AS-IS 서비스단 앞 쪽인 위에서 전기되었다면 항상 예외를 발생시켰으니 의미 없음.
       */
      boolean checkPosted = false;
      if ("N".equals(autoPostYn)) {
        checkPosted = true;
      }
      deleteGlJournal(data.getAckSlipId(), checkPosted);

      // 히스토리에 전표ID 제거(해당 전표ID를 보던 모든 히스토리에서 제거)
      fAReplcProcessMapper.updateAssetHistoryClearAccSlpId(data.getAckSlipId());

      // 자산의 전표ID 제거(해당 전표ID를 바라보던 모든 자산에서 제거)
      fAReplcProcessMapper.updateFixInterfaceClearAckSlipId(data.getOfficeId(), data.getAckSlipId());
    }
    return;
  }

  /**
   * 현재 사용자 조회
   *
   * @return 현재 사용자 ID
   */
  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }

}
