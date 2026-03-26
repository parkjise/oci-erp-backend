/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalEmailService.java (appr-service)
 * 설명        : 결재 승인/반려 메일 발송 서비스
 * 변경이력    :
 * - 2026.02.13 : AI Assistant (신규 작성)
 */
package com.ocic.onerp.appr.service.email;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import com.ocic.onerp.appr.dto.AppDocumentDto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.ocic.onerp.appr.mapper.ApprovalEmailMapper;
import com.ocic.onerp.common.service.EmailService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 결재 완료 및 반려 시 메일 발송을 담당하는 서비스 클래스입니다.
 * common-lib의 EmailService를 사용하여 메일을 발송합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalEmailService {
    
    private final EmailService emailService;
    private final ApprovalEmailMapper emailMapper;

    @Value("${app.frontend-url:http://localhost:5174}")
    private String frontendUrl;

    /**
     * 버튼 스타일 정의 (공통)
     */
    private String getButtonStyle() {
        return "display: inline-block; padding: 12px 24px; background-color: #0066cc; color: #ffffff; " +
               "text-decoration: none; border-radius: 4px; font-weight: bold; margin-top: 20px; " +
               "box-shadow: 0 2px 4px rgba(0,0,0,0.1);";
    }

    /**
     * 문서보기 링크 생성
     */
    private String buildViewLink(Long docId) {
        String url = frontendUrl + "/appr/approval/write?docId=" + docId;
        return "<div style=\"text-align: center;\">" +
               "  <a href=\"" + url + "\" style=\"" + getButtonStyle() + "\">문서보기</a>" +
               "</div>";
    }

    /**
     * 권한신청 승인 메일 발송
     * Oracle: P_ONERP_SENDMAIL_PKG.appl_role_approve()
     * 
     * @param docId 결재 문서 ID
     * @param officeId 부지사무소 ID
     */
    public void sendApprovalRoleEmail(Long docId, String officeId) {
        try {
            // 1. 수신자 조회 (권한신청자)
            List<Map<String, Object>> recipients = 
                emailMapper.selectApprovalRoleRecipients(officeId, docId);
            
            if (recipients == null || recipients.isEmpty()) {
                log.warn("권한신청 수신자 없음: docId={}", docId);
                return;
            }
            
            // 2. 메일 제목 및 내용 구성
            String subject = "권한신청 승인 및 적용 완료";
            String htmlContent = buildApprovalRoleHtml(docId);
            
            // 3. 메일 발송
            for (Map<String, Object> recipient : recipients) {
                String toEmail = recipient.get("emailId").toString();
                String empName = recipient.get("empName").toString();
                
                emailService.sendHtmlEmail(toEmail, subject, htmlContent);
                log.info("권한신청 메일 발송: {} -> {}", empName, toEmail);
            }
            
            log.info("권한신청 승인 메일 발송 완료: docId={}, recipientCount={}", docId, recipients.size());
            
        } catch (Exception e) {
            // 메일 발송 실패 → 로그만 남김 (결재 진행에 영향 없음)
            log.error("권한신청 메일 발송 실패: docId={}, error={}", docId, e.getMessage());
        }
    }

    /**
     * 구매요청 승인 메일 발송
     * Oracle: P_ONERP_SENDMAIL_PKG.purreq_approve()
     * 
     * @param docId 결재 문서 ID
     */
    public void sendPurreqApprovalEmail(Long docId) {
        try {
            // 1. 구매요청 정보 조회
            Map<String, Object> purreqData = emailMapper.selectPurreqByDocId(docId);
            if (purreqData == null) {
                log.warn("구매요청 정보 없음: docId={}", docId);
                return;
            }
            
            // 2. 수신자 조회 (구매담당자 + 입고담당자)
            List<Map<String, Object>> recipients = 
                emailMapper.selectPurreqRecipients(docId);
            
            if (recipients == null || recipients.isEmpty()) {
                log.warn("구매요청 수신자 없음: docId={}", docId);
                return;
            }
            
            // 3. 메일 전송
            String subject = "구매요청 승인 완료";
            String htmlContent = buildPurreqHtml(purreqData);
            
            for (Map<String, Object> recipient : recipients) {
                String toEmail = recipient.get("emailId").toString();
                String empName = recipient.get("empName").toString();
                
                emailService.sendHtmlEmail(toEmail, subject, htmlContent);
                log.info("구매요청 메일 발송: {} -> {}", empName, toEmail);
            }
            
            log.info("구매요청 승인 메일 발송 완료: docId={}, recipientCount={}", docId, recipients.size());
            
        } catch (Exception e) {
            log.error("구매요청 메일 발송 실패: docId={}, error={}", docId, e.getMessage());
        }
    }

    /**
     * 반려 메일 발송 (품목신청, 거래처신청 등)
     * Oracle: P_ONERP_SENDMAIL_PKG.appl_matcode_return(), 
     *         P_ONERP_SENDMAIL_PKG.appl_customer_return()
     * 
     * @param docId 결재 문서 ID
     * @param docType 문서 타입 (예: "품목등록신청", "거래처등록신청", "권한신청")
     * @param reason 반려 사유
     */
    public void sendReturnEmail(Long docId, String docType, String reason) {
        try {
            // 1. 신청자 정보 조회
            Map<String, Object> requester = emailMapper.selectRequesterByDocId(docId);
            
            if (requester == null) {
                log.warn("신청자 정보 없음: docId={}", docId);
                return;
            }
            
            // 2. 수신자 메일
            String toEmail = requester.get("emailId").toString();
            String empName = requester.get("empName").toString();
            
            // 3. 메일 제목 및 내용
            String subject = docType + " 반려";
            String htmlContent = buildReturnHtml(docType, reason, docId);
            
            // 4. 메일 발송
            emailService.sendHtmlEmail(toEmail, subject, htmlContent);
            log.info("반려 메일 발송: {} -> {} ({})", empName, toEmail, docType);
            
        } catch (Exception e) {
            log.error("반려 메일 발송 실패: docId={}, error={}", docId, e.getMessage());
        }
    }

    /**
     * 권한신청 승인 HTML 메일 템플릿 생성
     */
    private String buildApprovalRoleHtml(Long docId) {
        String currentTime = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        return "<html>" +
               "<body style=\"font-family: 맑은 고딕, Arial; font-size: 12pt;\">" +
               "<div style=\"border: 1px solid #cccccc; padding: 20px; border-radius: 5px;\">" +
               "  <h2 style=\"color: #333333; border-bottom: 2px solid #0066cc; padding-bottom: 10px;\">" +
               "    권한신청 승인 및 적용 완료" +
               "  </h2>" +
               "  <p><strong>승인일시:</strong> " + currentTime + "</p>" +
               "  <p>신청하신 권한을 적용하였으니, 확인해 보시기 바랍니다.</p>" +
               buildViewLink(docId) +
               "  <hr style=\"border: none; border-top: 1px solid #eeeeee; margin: 20px 0;\">" +
               "  <p style=\"color: #666666; font-size: 10pt;\">" +
               "    이 메일은 자동으로 발송된 메시지입니다. 문의사항은 관리자에게 연락해주세요." +
               "  </p>" +
               "</div>" +
               "</body>" +
               "</html>";
    }

    /**
     * 구매요청 승인 HTML 메일 템플릿 생성
     */
    private String buildPurreqHtml(Map<String, Object> purreqData) {
        String currentTime = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        String reqNo = purreqData.get("reqNo") != null ? 
                       purreqData.get("reqNo").toString() : "-";
        String requester = purreqData.get("requester") != null ? 
                           purreqData.get("requester").toString() : "-";
        String matName = purreqData.get("matName") != null ? 
                         purreqData.get("matName").toString() : "-";
        
        return "<html>" +
               "<body style=\"font-family: 맑은 고딕, Arial; font-size: 12pt;\">" +
               "<div style=\"border: 1px solid #cccccc; padding: 20px; border-radius: 5px;\">" +
               "  <h2 style=\"color: #333333; border-bottom: 2px solid #0066cc; padding-bottom: 10px;\">" +
               "    구매요청 승인 완료" +
               "  </h2>" +
               "  <p><strong>승인일시:</strong> " + currentTime + "</p>" +
               "  <table border=\"1\" cellpadding=\"10\" style=\"border-collapse: collapse; width: 100%; margin: 20px 0;\">" +
               "    <tr style=\"background-color: #f5f5f5;\">" +
               "      <td style=\"width: 30%; font-weight: bold;\">요청번호</td>" +
               "      <td>" + reqNo + "</td>" +
               "    </tr>" +
               "    <tr>" +
               "      <td style=\"font-weight: bold;\">요청자</td>" +
               "      <td>" + requester + "</td>" +
               "    </tr>" +
               "    <tr style=\"background-color: #f5f5f5;\">" +
               "      <td style=\"font-weight: bold;\">요청품목</td>" +
               "      <td>" + matName + "</td>" +
               "    </tr>" +
               "  </table>" +
               "  <p>구매요청이 승인되었으니, 확인해 보시기 바랍니다.</p>" +
               buildViewLink(Long.valueOf(purreqData.get("docId") != null ? purreqData.get("docId").toString() : "0")) +
               "  <hr style=\"border: none; border-top: 1px solid #eeeeee; margin: 20px 0;\">" +
               "  <p style=\"color: #666666; font-size: 10pt;\">" +
               "    이 메일은 자동으로 발송된 메시지입니다. 문의사항은 관리자에게 연락해주세요." +
               "  </p>" +
               "</div>" +
               "</body>" +
               "</html>";
    }

    /**
     * 반려 HTML 메일 템플릿 생성
     */
    private String buildReturnHtml(String docType, String reason, Long docId) {
        String currentTime = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        return "<html>" +
               "<body style=\"font-family: 맑은 고딕, Arial; font-size: 12pt;\">" +
               "<div style=\"border: 1px solid #cccccc; padding: 20px; border-radius: 5px;\">" +
               "  <h2 style=\"color: #c60c30; border-bottom: 2px solid #c60c30; padding-bottom: 10px;\">" +
               "    " + docType + " 반려" +
               "  </h2>" +
               "  <p><strong>반려일시:</strong> " + currentTime + "</p>" +
               "  <div style=\"background-color: #fff5f5; padding: 15px; border-left: 4px solid #c60c30; margin: 20px 0;\">" +
               "    <p><strong>반려사유:</strong></p>" +
               "    <p>" + reason + "</p>" +
               "  </div>" +
               "  <p>신청하신 " + docType + "을 반려하였으니, 확인해 보시기 바랍니다.</p>" +
               buildViewLink(docId) +
               "  <hr style=\"border: none; border-top: 1px solid #eeeeee; margin: 20px 0;\">" +
               "  <p style=\"color: #666666; font-size: 10pt;\">" +
               "    이 메일은 자동으로 발송된 메시지입니다. 문의사항은 관리자에게 연락해주세요." +
               "  </p>" +
               "</div>" +
               "</body>" +
               "</html>";
    }

    /**
     * 공통 결재 알림 메일 발송
     * 
     * @param doc 대상 결재 문서
     * @param targetUserGuids 메일 수신자들의 EMP_CODE 리스트
     * @param emailType 메일 유형 (DRAFT_REQ, NEXT_APPR, COMPLETED, REJECTED, RECEIVER_REQ, REFERENCE)
     * @param comment 추가 의견/사유 (반려 사유 등)
     */
    public void sendGenericEmail(AppDocumentDto doc, List<String> targetUserGuids, String emailType, String comment) {
        if (targetUserGuids == null || targetUserGuids.isEmpty() || doc == null) return;
        
        try {
            List<Map<String, Object>> recipients = emailMapper.selectEmployeeEmails(targetUserGuids);
            if (recipients == null || recipients.isEmpty()) return;

            String subject = "";
            String titleMsg = "";
            String bodyColor = "#0066cc";
            
            switch (emailType) {
                case "DRAFT_REQ":
                case "NEXT_APPR":
                    subject = "[결재요청] " + doc.getDocTitle() + " 결재를 부탁드립니다.";
                    titleMsg = "결재 요청 알림";
                    break;
                case "REFERENCE":
                    subject = "[참조알림] " + doc.getDocTitle() + " 문서가 공유되었습니다.";
                    titleMsg = "결재 참조 알림";
                    break;
                case "COMPLETED":
                    subject = "[결재완료] " + doc.getDocTitle() + " 결재가 완료되었습니다.";
                    titleMsg = "결재 완료 알림";
                    break;
                case "RECEIVER_REQ":
                    subject = "[수신대기] " + doc.getDocTitle() + " 부서 수신 문서가 도착했습니다.";
                    titleMsg = "수신 결재 요청";
                    break;
                case "REJECTED":
                    subject = "[결재반려] " + doc.getDocTitle() + " 문서가 반려되었습니다.";
                    titleMsg = "결재 반려 알림";
                    bodyColor = "#c60c30";
                    break;
                default:
                    subject = "[알림] " + doc.getDocTitle();
                    titleMsg = "문서 알림";
            }
            
            String htmlContent = buildGenericHtml(doc, titleMsg, bodyColor, comment);
            
            for (Map<String, Object> recipient : recipients) {
                Object emailObj = recipient.get("emailId");
                if (emailObj == null) continue;
                String toEmail = emailObj.toString();
                String empName = recipient.get("empName") != null ? recipient.get("empName").toString() : "";
                
                emailService.sendHtmlEmail(toEmail, subject, htmlContent);
                log.info("공통 메일 발송 ({}): {} -> {}", emailType, empName, toEmail);
            }
        } catch (Exception e) {
            log.error("공통 메일 발송 실패: docId={}, type={}, error={}", doc.getDocId(), emailType, e.getMessage());
        }
    }

    /**
     * 공통 HTML 메일 템플릿 생성
     */
    private String buildGenericHtml(AppDocumentDto doc, String titleMsg, String highlightColor, String comment) {
        String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String drafter = (doc.getWriterName() != null ? doc.getWriterName() : "-") + 
                         (doc.getWriterDeptName() != null ? " (" + doc.getWriterDeptName() + ")" : "");
        
        StringBuilder sb = new StringBuilder();
        sb.append("<html><body style=\"font-family: 맑은 고딕, Arial; font-size: 12pt;\">");
        sb.append("<div style=\"border: 1px solid #cccccc; padding: 20px; border-radius: 5px;\">");
        sb.append("  <h2 style=\"color: ").append(highlightColor).append("; border-bottom: 2px solid ");
        sb.append(highlightColor).append("; padding-bottom: 10px;\">").append(titleMsg).append("</h2>");
        sb.append("  <table border=\"1\" cellpadding=\"10\" style=\"border-collapse: collapse; width: 100%; margin: 20px 0;\">");
        sb.append("    <tr style=\"background-color: #f5f5f5;\"><td style=\"width: 30%; font-weight: bold;\">문서제목</td><td>").append(doc.getDocTitle() != null ? doc.getDocTitle() : "-").append("</td></tr>");
        sb.append("    <tr><td style=\"font-weight: bold;\">기안자</td><td>").append(drafter).append("</td></tr>");
        
        if (doc.getSubmittedAt() != null) {
            sb.append("    <tr style=\"background-color: #f5f5f5;\"><td style=\"font-weight: bold;\">기안일시</td><td>").append(doc.getSubmittedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))).append("</td></tr>");
        }
        sb.append("  </table>");
        
        if (comment != null && !comment.isEmpty()) {
            sb.append("  <div style=\"background-color: #fff5f5; padding: 15px; border-left: 4px solid ").append(highlightColor).append("; margin: 20px 0;\">");
            sb.append("    <p><strong>의견/사유:</strong></p><p>").append(comment.replace("\n", "<br>")).append("</p></div>");
        }
        
        sb.append("  <p>자세한 내용은 아래 [문서보기] 버튼을 클릭하여 결재 문서에서 확인해 주시기 바랍니다.</p>");
        sb.append(buildViewLink(doc.getDocId()));
        sb.append("  <hr style=\"border: none; border-top: 1px solid #eeeeee; margin: 20px 0;\">");
        sb.append("  <p style=\"color: #666666; font-size: 10pt;\">이 메일은 자동으로 발송된 메시지입니다. 문의사항은 관리자에게 연락해주세요.</p>");
        sb.append("</div></body></html>");
        
        return sb.toString();
    }
}
