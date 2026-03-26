/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MyBatisConfig.java (common-lib)
 * 설명        : MyBatis 설정 및 SQL 로깅 인터셉터 자동 등록
 * 변경이력    :
 * - 2025.11.04 : ckkim (최초 작성)
 */
package com.ocic.onerp.common.config;

import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.boot.autoconfigure.SqlSessionFactoryBeanCustomizer;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ocic.onerp.common.audit.AuditFieldInterceptor;
import com.ocic.onerp.common.logging.SqlLoggingInterceptor;

import lombok.extern.slf4j.Slf4j;

/**
 * MyBatis 설정 클래스
 * SQL 로깅 인터셉터 및 감사 필드 자동 설정 인터셉터를 자동으로 등록합니다.
 */
@Slf4j
@Configuration
@ConditionalOnClass(SqlSessionFactory.class)
public class MyBatisConfig {

    /**
     * 감사 필드 자동 설정 인터셉터를 Bean으로 등록합니다.
     */
    @Bean
    public AuditFieldInterceptor auditFieldInterceptor() {
        log.info("Registering AuditFieldInterceptor for automatic audit field setting");
        return new AuditFieldInterceptor();
    }

    /**
     * SQL 로깅 인터셉터를 Bean으로 등록합니다.
     */
    @Bean
    public SqlLoggingInterceptor sqlLoggingInterceptor() {
        log.info("Registering SqlLoggingInterceptor for SQL execution logging");
        return new SqlLoggingInterceptor();
    }

    /**
     * SqlSessionFactory에 인터셉터를 자동으로 추가합니다.
     * Spring Boot의 자동 설정을 활용하여 MyBatis Configuration에 인터셉터를 추가합니다.
     * 순서: AuditFieldInterceptor가 먼저 실행되어 감사 필드를 설정한 후, SqlLoggingInterceptor가 로깅합니다.
     */
    @Bean
    public SqlSessionFactoryBeanCustomizer sqlSessionFactoryBeanCustomizer(
            AuditFieldInterceptor auditInterceptor,
            SqlLoggingInterceptor sqlInterceptor) {
        return factoryBean -> {
            try {
                // SqlSessionFactoryBean에 인터셉터 추가 (순서 중요: audit이 먼저)
                Interceptor[] plugins = {auditInterceptor, sqlInterceptor};
                factoryBean.setPlugins(plugins);
                log.info("MyBatis interceptors (AuditFieldInterceptor, SqlLoggingInterceptor) have been added to SqlSessionFactory");
            } catch (Exception e) {
                log.warn("Failed to add interceptors to SqlSessionFactory: {}", e.getMessage());
            }
        };
    }
}

