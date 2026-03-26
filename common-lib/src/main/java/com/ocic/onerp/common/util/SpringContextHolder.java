/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SpringContextHolder.java (common-lib)
 * 설명        : Spring ApplicationContext 접근 헬퍼
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.util;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * static 컨텍스트에서 Bean을 가져와야 할 때 사용합니다.
 */
@Component
public class SpringContextHolder implements ApplicationContextAware {

  private static ApplicationContext CONTEXT;

  @Override
  public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
    CONTEXT = applicationContext;
  }

  public static <T> T getBean(Class<T> clazz) {
    return CONTEXT.getBean(clazz);
  }

  public static Object getBean(String name) {
    return CONTEXT.getBean(name);
  }
}
