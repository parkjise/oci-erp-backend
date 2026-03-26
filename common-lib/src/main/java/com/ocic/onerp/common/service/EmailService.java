/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EmailService.java (common-lib)
 * 설명        : 공통 메일 발송 서비스 클래스
 * 변경이력    :
 * - 2026.01.13 : AI Assistant (공통 라이브러리로 이동)
 */
package com.ocic.onerp.common.service;

import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnBean(JavaMailSender.class)
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username:ocise-erp@ocise.co.kr}")
    private String fromEmail;

    /**
     * 임시 비밀번호 생성 (8자리 랜덤 문자열)
     */
    public String generateRandomPassword(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }

        return sb.toString();
    }

    /**
     * 임시 비밀번호 안내 메일 발송
     */
    public void sendPasswordResetEmail(String toEmail, String empName, String newPassword) throws MessagingException, UnsupportedEncodingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setFrom(fromEmail, "OnERP");
        helper.setTo(toEmail);
        helper.setSubject("OCISE ONERP 비밀번호 초기화");

        String htmlContent = buildEmailTemplate(newPassword);
        helper.setText(htmlContent, true);

        mailSender.send(message);

        log.info("임시 비밀번호 메일 발송 완료: {} -> {}", empName, toEmail);
    }

    /**
     * HTML 메일 템플릿 생성
     */
    private String buildEmailTemplate(String newPassword) {
        return "<!DOCTYPE html>\n" +
               "<html>\n" +
               "<body>\n" +
               "    <div style=\"border-radius: 5px;border: 1px solid #a0a0a0;width: 421px;\">\n" +
               "        <div style=\"text-align: center;font-size: 20px;font-weight: 700;color: #ffffff;padding: 10px;border-bottom: 1px solid #a0a0a0;background: #808080;border-radius: 4px 4px 0px 0px;\">\n" +
               "            임시 비밀번호 발급 안내\n" +
               "        </div>\n" +
               "        <div style=\"padding: 20px;text-align: center;font-size: 10pt;font-family: 맑은 고딕;\">\n" +
               "            <p>임시 비밀번호를 발송드립니다.</p>\n" +
               "            <p>&nbsp;</p>\n" +
               "            <p>로그인 화면에서 아래 발급된 임시 비밀번호를 사용하여 새로운 비밀번호로 변경 시 이용이 가능합니다.</p>\n" +
               "            <p>&nbsp;</p>\n" +
               "            <p>정보보안관리규정 제 3장 제 7조에 의거, 개인별 사용자 계정 및 패스워드의 기밀을 유지해야 하며, 타인에게 절대 공유하여서는 아니되고, 본래의 발급 목적으로만 사용하여야 합니다.</p>\n" +
               "        </div>\n" +
               "        <div style=\"padding-bottom: 30px;text-align: center;font-size: 20pt;\">\n" +
               "            비밀번호 : [<span style=\"font-weight: 700;color: #bf4d4d;\">" + newPassword + "</span>]\n" +
               "        </div>\n" +
               "    </div>\n" +
               "</body>\n" +
               "</html>";
    }

    /**
     * 일반 텍스트 메일 발송
     */
    public void sendSimpleEmail(String toEmail, String subject, String text) throws MessagingException, UnsupportedEncodingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");

        helper.setFrom(fromEmail, "OnERP");
        helper.setTo(toEmail);
        helper.setSubject(subject);
        helper.setText(text, false); // HTML이 아님

        mailSender.send(message);

        log.info("단순 메일 발송 완료: {} -> {}", subject, toEmail);
    }

    /**
     * HTML 메일 발송
     */
    public void sendHtmlEmail(String toEmail, String subject, String htmlContent) throws MessagingException, UnsupportedEncodingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setFrom(fromEmail, "OnERP");
        helper.setTo(toEmail);
        helper.setSubject(subject);
        helper.setText(htmlContent, true);

        mailSender.send(message);

        log.info("HTML 메일 발송 완료: {} -> {}", subject, toEmail);
    }
}