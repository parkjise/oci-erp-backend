/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprServiceApplication.java
 * 설명        : 전자결재 서비스의 메인 애플리케이션 클래스
 * 변경이력    :
 * - 2026.01.06 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = { "com.ocic.onerp.appr", "com.ocic.onerp.common" })
public class ApprServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApprServiceApplication.class, args);
    }

}
