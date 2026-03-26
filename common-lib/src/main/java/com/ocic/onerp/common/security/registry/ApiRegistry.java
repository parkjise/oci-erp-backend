/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiRegistry.java (common-lib)
 * 설명        : API 자동 등록 메커니즘
 *              애플리케이션 시작 시 컨트롤러를 스캔하여 API 정보를 추출하고 DB에 등록합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.registry;

import com.ocic.onerp.common.security.mapper.ApiPermissionMapper;
import com.ocic.onerp.common.security.model.ApiInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationContext;
import org.springframework.context.event.EventListener;

@Slf4j
public class ApiRegistry {

  private final ApiPermissionMapper apiPermissionMapper;
  private final ApplicationContext applicationContext;

  @Value("${spring.application.name:unknown}")
  private String applicationName;

  public ApiRegistry(ApiPermissionMapper apiPermissionMapper,
      ApplicationContext applicationContext) {
    this.apiPermissionMapper = apiPermissionMapper;
    this.applicationContext = applicationContext;
  }

  /**
   * 애플리케이션 시작 완료 후 API 자동 등록
   */
  @EventListener(ApplicationReadyEvent.class)
  public void registerApis() {
    try {
      String serviceNameCode = getServiceNameCode(applicationName);
      String[] controllerBeans = applicationContext
          .getBeanNamesForAnnotation(org.springframework.web.bind.annotation.RestController.class);

      if (controllerBeans.length == 0) {
        return;
      }

      int registeredCount = registerApisFromControllers(controllerBeans, serviceNameCode);
      if (registeredCount > 0) {
        log.info("API auto-registration completed: {} ({} APIs)", applicationName, registeredCount);
      }
    } catch (Exception e) {
      log.error("API auto-registration failed: {}", applicationName, e);
    }
  }

  /**
   * 두 경로를 결합합니다 (중복 prefix 제거)
   */
  private String combinePaths(String basePath, String methodPath) {
    if (basePath == null || basePath.isEmpty()) {
      return methodPath != null ? methodPath : "";
    }
    if (methodPath == null || methodPath.isEmpty()) {
      return basePath;
    }
    
    // 앞뒤 공백 제거 및 슬래시 정규화
    String base = basePath.trim().replaceAll("/+$", ""); // 끝의 슬래시 제거
    String method = methodPath.trim().replaceAll("^/+", ""); // 앞의 슬래시 제거
    
    // basePath가 /api로 시작하고 methodPath도 /api로 시작하는 경우 중복 제거
    if (base.startsWith("/api/") && method.startsWith("api/")) {
      method = method.substring(4); // "api/" 제거
    } else if (base.equals("/api") && method.startsWith("api/")) {
      method = method.substring(4); // "api/" 제거
    }
    
    return base + (method.isEmpty() ? "" : "/" + method);
  }

  /**
   * 경로를 정규화합니다 (연속된 슬래시 제거, 중복 prefix 제거)
   */
  private String normalizePath(String path) {
    if (path == null || path.isEmpty()) {
      return "";
    }
    
    // 앞뒤 공백 제거 및 연속된 슬래시를 하나로 통합
    String normalized = path.trim().replaceAll("/+", "/");
    
    // 중복된 /api prefix 제거 (예: /api/api/system -> /api/system)
    while (normalized.startsWith("/api/api/")) {
      normalized = normalized.substring(4); // "/api" 제거
    }
    if (normalized.equals("/api/api")) {
      normalized = "/api";
    }
    
    return normalized;
  }

  /**
   * 서비스별 경로를 Gateway 경로로 변환
   * 중복된 /api prefix를 제거하고 정규화합니다.
   */
  private String convertToGatewayPath(String servicePath) {
    if (servicePath == null || servicePath.isEmpty()) {
      return "/api";
    }
    
    // 이미 정규화된 경로이므로 추가 정규화는 필요 없음
    String normalized = servicePath;
    
    // 이미 /api로 시작하는 경우 그대로 반환
    if (normalized.startsWith("/api/") || normalized.equals("/api")) {
      return normalized;
    } else {
      // /api가 없는 경우 추가
      return "/api" + (normalized.startsWith("/") ? normalized : "/" + normalized);
    }
  }

  /**
   * API ID 생성 예: API_AUTH_RESET_PASSWORD_POST
   * 중복된 prefix를 제거합니다.
   */
  private String generateApiId(String apiPath, String httpMethod, String serviceNameCode) {
    // 경로를 정제: 특수문자를 언더스코어로 변환하고 연속된 언더스코어를 하나로 통합
    String sanitized = apiPath.replaceAll("[^a-zA-Z0-9]", "_").replaceAll("_+", "_").toUpperCase();
    
    // 앞뒤 언더스코어 제거
    if (sanitized.startsWith("_")) {
      sanitized = sanitized.substring(1);
    }
    if (sanitized.endsWith("_")) {
      sanitized = sanitized.substring(0, sanitized.length() - 1);
    }
    
    // API_ prefix 제거 (이미 포함되어 있을 수 있음)
    if (sanitized.startsWith("API_")) {
      sanitized = sanitized.substring(4);
    }
    
    // 서비스명 prefix 제거 (중복 방지)
    String servicePrefix = serviceNameCode.toUpperCase() + "_";
    if (sanitized.startsWith(servicePrefix)) {
      sanitized = sanitized.substring(servicePrefix.length());
    }
    
    // 최종 API ID 생성: API_서비스명_경로_HTTP메서드
    return "API_" + serviceNameCode.toUpperCase() + "_" + sanitized + "_" + httpMethod.toUpperCase();
  }

  /**
   * 컨트롤러에서 API 정보 추출 및 DB 등록
   */
  private int registerApisFromControllers(String[] controllerBeanNames, String serviceNameCode) {
    int registeredCount = 0;

    for (String beanName : controllerBeanNames) {
      try {
        if ("openApiResource".equals(beanName)) {
          continue;
        }

        Object controllerBean = applicationContext.getBean(beanName);
        Class<?> controllerClass = controllerBean.getClass();

        if (controllerClass.getName().contains("$$")) {
          controllerClass = controllerClass.getSuperclass();
        }

        String basePath = "";
        if (controllerClass
            .isAnnotationPresent(org.springframework.web.bind.annotation.RequestMapping.class)) {
          String[] paths = controllerClass
              .getAnnotation(org.springframework.web.bind.annotation.RequestMapping.class).value();
          if (paths.length > 0 && !paths[0].isEmpty()) {
            basePath = paths[0];
          }
        }

        java.lang.reflect.Method[] methods = controllerClass.getMethods();
        for (java.lang.reflect.Method method : methods) {
          if (method.getDeclaringClass() == Object.class) {
            continue;
          }

          String httpMethod = null;
          String path = basePath;
          String apiName = null;
          String apiDescription = null;

          if (method.isAnnotationPresent(io.swagger.v3.oas.annotations.Operation.class)) {
            io.swagger.v3.oas.annotations.Operation operation =
                method.getAnnotation(io.swagger.v3.oas.annotations.Operation.class);
            apiName = operation.summary();
            apiDescription = operation.description();
          }

          if (method
              .isAnnotationPresent(org.springframework.web.bind.annotation.GetMapping.class)) {
            httpMethod = "GET";
            org.springframework.web.bind.annotation.GetMapping mapping =
                method.getAnnotation(org.springframework.web.bind.annotation.GetMapping.class);
            if (mapping.value().length > 0) {
              path = combinePaths(basePath, mapping.value()[0]);
            }
          } else if (method
              .isAnnotationPresent(org.springframework.web.bind.annotation.PostMapping.class)) {
            httpMethod = "POST";
            org.springframework.web.bind.annotation.PostMapping mapping =
                method.getAnnotation(org.springframework.web.bind.annotation.PostMapping.class);
            if (mapping.value().length > 0) {
              path = combinePaths(basePath, mapping.value()[0]);
            }
          } else if (method
              .isAnnotationPresent(org.springframework.web.bind.annotation.PutMapping.class)) {
            httpMethod = "PUT";
            org.springframework.web.bind.annotation.PutMapping mapping =
                method.getAnnotation(org.springframework.web.bind.annotation.PutMapping.class);
            if (mapping.value().length > 0) {
              path = combinePaths(basePath, mapping.value()[0]);
            }
          } else if (method
              .isAnnotationPresent(org.springframework.web.bind.annotation.DeleteMapping.class)) {
            httpMethod = "DELETE";
            org.springframework.web.bind.annotation.DeleteMapping mapping =
                method.getAnnotation(org.springframework.web.bind.annotation.DeleteMapping.class);
            if (mapping.value().length > 0) {
              path = combinePaths(basePath, mapping.value()[0]);
            }
          } else if (method
              .isAnnotationPresent(org.springframework.web.bind.annotation.PatchMapping.class)) {
            httpMethod = "PATCH";
            org.springframework.web.bind.annotation.PatchMapping mapping =
                method.getAnnotation(org.springframework.web.bind.annotation.PatchMapping.class);
            if (mapping.value().length > 0) {
              path = combinePaths(basePath, mapping.value()[0]);
            }
          } else if (method
              .isAnnotationPresent(org.springframework.web.bind.annotation.RequestMapping.class)) {
            org.springframework.web.bind.annotation.RequestMapping mapping =
                method.getAnnotation(org.springframework.web.bind.annotation.RequestMapping.class);
            httpMethod = mapping.method().length > 0 ? mapping.method()[0].name() : "GET";
            if (mapping.value().length > 0) {
              path = combinePaths(basePath, mapping.value()[0]);
            }
          }

          if (httpMethod != null && path != null) {
            try {
              ApiInfo apiInfo = new ApiInfo();
              // 경로 정규화: 연속된 슬래시 제거 및 중복 prefix 제거
              String normalizedPath = normalizePath(path);
              String gatewayPath = convertToGatewayPath(normalizedPath);
              apiInfo.setApiId(generateApiId(gatewayPath, httpMethod, serviceNameCode));
              apiInfo.setApiPath(gatewayPath);
              apiInfo.setHttpMethodCode(httpMethod.toUpperCase());
              apiInfo.setServiceNameCode(serviceNameCode);
              apiInfo
                  .setApiName(apiName != null && !apiName.isEmpty() ? apiName : method.getName());
              apiInfo.setApiDescription(apiDescription);
              apiInfo.setAutoRegistered("Y");
              apiInfo.setRequiresAuth("Y");

              apiPermissionMapper.upsertApi(apiInfo);
              registeredCount++;
            } catch (Exception e) {
              log.warn("Failed to register API: {} {} - {}", httpMethod, path, e.getMessage());
            }
          }
        }
      } catch (Exception e) {
        log.warn("Failed to scan controller: {}", beanName, e);
      }
    }

    return registeredCount;
  }

  /**
   * 애플리케이션명을 서비스명 코드로 변환 예: "system-service" -> "SYSTEM"
   */
  private String getServiceNameCode(String applicationName) {
    if (applicationName == null) {
      return "UNKNOWN";
    }
    return applicationName.toLowerCase().replace("-service", "").toUpperCase();
  }
}

