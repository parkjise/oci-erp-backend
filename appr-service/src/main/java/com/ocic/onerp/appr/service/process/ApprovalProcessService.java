/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalProcessService.java
 * 설명        : 결재 승인 프로세스 메인 서비스 (Oracle P_ONERP_APPROVAL_PKG 변환)
 * 변경이력    :
 * - 2026.02.13 : AI Assistant (신규 작성)
 * - 2026.02.24 : Review: @Deprecated 전환 — ApprovalPostProcessDispatcher로 대체
 */
package com.ocic.onerp.appr.service.process;

import org.springframework.stereotype.Service;
import com.ocic.onerp.common.exception.OnerpBizException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 결재 문서의 FormId별 승인 프로세스를 라우팅하는 메인 서비스.
 * Oracle의 P_ONERP_APPROVAL_PKG.main() 프로시저를 직접 변환한 레거시 구현입니다.
 *
 * <p><b>⚠ 이 클래스는 더 이상 사용하지 않습니다.</b>
 *
 * <p>결재 후처리 흐름은 아래 클래스들로 대체되었습니다:
 * <ul>
 *   <li>{@link ApprovalPostProcessDispatcher} — Strategy 패턴으로 formId별 후처리기를 동적 디스패치</li>
 *   <li>{@link RemoteApprovalPostProcessor} — YAML 설정 기반 REST 원격 콜백 호출</li>
 *   <li>{@code ApprovalCallbackService} (fcm-service) — 콜백 수신 후 실제 DB 처리</li>
 * </ul>
 *
 * <p><b>마이그레이션 가이드:</b> 새로운 formId 후처리 추가 시 {@code application.yml}의
 * {@code approval.post-process.endpoints}에 URL을 등록하면 됩니다.
 *
 * @deprecated {@link ApprovalPostProcessDispatcher}를 사용하세요.
 * @see ApprovalPostProcessDispatcher
 * @see RemoteApprovalPostProcessor
 */
@Deprecated(since = "2026-02-24", forRemoval = true)
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalProcessService {
    
    private final ApprovalExecutionService approvalExecutionService;
    private final PaymentApprovalService paymentApprovalService;
    private final HRApprovalService hrApprovalService;
    private final SalesApprovalService salesApprovalService;
    private final AccountingApprovalService accountingApprovalService;
    private final TransferApprovalService transferApprovalService;
    
    /**
     * FormId별 결재 승인 프로세스 실행
     * 
     * @param docId 결재 문서 ID
     * @param formId 문서 형식 ID
     * @throws OnerpBizException 비즈니스 예외
     */
    public void processApproval(Long docId, Integer formId) {
        try {
            if (docId == null || docId == 0) {
                return;
            }
            
            if (formId == null) {
                log.warn("FormId가 NULL입니다: docId={}", docId);
                return;
            }
            
            log.info("결재 승인 프로세스 시작: docId={}, formId={}", docId, formId);
            
            switch (formId) {
                // 생산 관련
                case 3:
                    approvalExecutionService.wipProduct(docId);
                    break;
                
                // 지출결의 승인
                case 8:
                    accountingApprovalService.apApprove(docId);
                    break;
                
                // 구매요청 승인
                case 9:
                    approvalExecutionService.purreqApprove(docId);
                    break;
                
                // 매출전표 승인
                case 16:
                    salesApprovalService.arApprove(docId);
                    break;
                
                // TR 담보 승인
                case 28:
                    transferApprovalService.trCollateralApprove(docId);
                    break;
                
                // TR 담보 반환
                case 29:
                    transferApprovalService.trCollateralReturn(docId);
                    break;
                
                // TR 투자계획 승인
                case 30:
                    transferApprovalService.trInvestPlan(docId);
                    break;
                
                // 법인카드 거래처 추가/사용 승인
                case 31:
                    accountingApprovalService.apCardCust(docId);
                    break;
                
                // TR 고객계좌번호 변경 승인
                case 32:
                    transferApprovalService.trCustAcctNbrChg(docId);
                    break;
                
                // TR 슬립 승인 (출금/입금/대체)
                case 35, 37, 38:
                    transferApprovalService.trSlipApprove(docId);
                    break;
                
                // TR 내용증명 승인
                case 39:
                    transferApprovalService.trNotePayable(docId);
                    break;
                
                // 협조전 승인
                case 40:
                    transferApprovalService.lcCoopApprove(docId);
                    break;
                
                // 권한신청 승인
                case 42:
                    approvalExecutionService.applAuthApprove(docId);
                    break;
                
                // 지급처리 건별결재 승인
                case 43:
                    paymentApprovalService.paymentApprove(docId);
                    break;
                
                // 매출 interface 승인
                case 7:
                    salesApprovalService.arInterface(docId);
                    break;
                
                // 매출확정 Credit interface 승인
                case 58:
                    salesApprovalService.arCredit(docId);
                    break;
                
                // 지급처리 일괄결재 승인
                case 61:
                    paymentApprovalService.batchPaymentApprove(docId);
                    break;
                
                // 법인카드 지출결의 승인
                case 62, 63:
                    accountingApprovalService.accrdApprove(docId);
                    break;
                
                // 휴가신청 승인 as-IS if v_form in (47, 52) then ?
                case 47 ,52:                
                    hrApprovalService.hrApproveVacation(docId);
                    break;
                
                // 근무계획변경 승인 (52는 휴가신청과 중복, 별도 처리)
                //case 52:
                //    hrApprovalService.hrApproveWorkPlan(docId);
                //    break;
                
                default:
                    log.debug("FormId {}에 대한 승인 프로세스가 없습니다", formId);
            }
            
            log.info("결재 승인 프로세스 완료: docId={}, formId={}", docId, formId);
            
        } catch (Exception e) {
            log.error("결재 승인 프로세스 오류: docId={}, formId={}", docId, formId, e);
            throw new OnerpBizException("결재 승인 프로세스 실패: " + e.getMessage());
        }
    }
    
    /**
     * KTNET 전자결제 데이터 이관
     * DocId별로 공전소 연계 정보 생성
     * 
     * @param docId 결재 문서 ID
     */
    public void ktnetTransfer(Long docId) {
        try {
            approvalExecutionService.ktnetTransfer(docId);
        } catch (Exception e) {
            log.error("KTNET 이관 오류: docId={}", docId, e);
            // 이관 오류는 결재 프로세스 실패 원인이 아니므로 로그만 기록
        }
    }
}
