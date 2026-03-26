# --- Stage 1: Build Java applications ---
# FIX 1: 유일하게 성공적으로 다운로드된 'openjdk:21-ea-21-jdk-slim-bullseye' 태그를 사용합니다.
FROM openjdk:21-ea-21-jdk-slim-bullseye AS build
LABEL authors="onerp_adm"

# 1. Docker 빌더의 작업 디렉토리를 루트로 설정 (수정 없음)
# 모든 Gradle 명령은 이 디렉터리(/apps/build)를 기준으로 실행됩니다.
WORKDIR /apps/build 

# Copy all source files into the work directory
COPY . .

# Make gradlew executable
RUN chmod +x gradlew

# Download dependencies (Layer 4)
RUN ./gradlew dependencies --no-daemon

# Build all applications into JARs (Layer 5)
# JAR 파일은 이제 /apps/build/{service-name}/build/libs/ 경로에 남게 됩니다.
RUN ./gradlew clean bootJar --no-daemon 

# --- Stage 2: Define a Secure Base Runtime Image ---
# 다운로드가 확인된 JDK 21 이미지를 런타임 환경으로 재사용합니다.
FROM openjdk:21-ea-21-jdk-slim-bullseye AS base-runtime
WORKDIR /apps

# 타임존 설정 (한국 시간: Asia/Seoul)
# 타임존 데이터 설치 및 설정 (루트 권한 필요하므로 USER 전에 수행)
RUN apt-get update && apt-get install -y --no-install-recommends tzdata && \
    ln -snf /usr/share/zoneinfo/Asia/Seoul /etc/localtime && \
    echo Asia/Seoul > /etc/timezone && \
    apt-get clean && rm -rf /var/lib/apt/lists/*
ENV TZ=Asia/Seoul

# Security improvement: Create a non-root user and switch to it
RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring

# Default Entrypoint (will be overridden per service)
# JVM 타임존 옵션 추가 (Asia/Seoul)
ENTRYPOINT ["java", "-Duser.timezone=Asia/Seoul", "-jar", "app.jar"]


# --- Stage 3: Create Gateway Service Image ---
FROM base-runtime AS gateway-app
# FIX: 작업 디렉터리 (/apps/build)를 기준으로 JAR 파일을 직접 복사합니다.
COPY --from=build /apps/build/gateway-service/build/libs/gateway-service-*.jar app.jar
EXPOSE 8081

# --- Stage 4: Create Auth Service Image ---
FROM base-runtime AS auth-app
# FIX: 작업 디렉터리 (/apps/build)를 기준으로 JAR 파일을 직접 복사합니다.
COPY --from=build /apps/build/auth-service/build/libs/auth-service-*.jar app.jar
EXPOSE 8082

# --- Stage 5: Create System Service Image ---
FROM base-runtime AS system-app
# FIX: 작업 디렉터리 (/apps/build)를 기준으로 JAR 파일을 직접 복사합니다.
COPY --from=build /apps/build/system-service/build/libs/system-service-*.jar app.jar
EXPOSE 8083

# --- Stage 6: Create Fcm Service Image ---
FROM base-runtime AS fcm-app
# FIX: 작업 디렉터리 (/apps/build)를 기준으로 JAR 파일을 직접 복사합니다.
COPY --from=build /apps/build/fcm-service/build/libs/fcm-service-*.jar app.jar
EXPOSE 8084

# --- Stage 7: Create Appr Service Image ---
FROM base-runtime AS appr-app
# FIX: 작업 디렉터리 (/apps/build)를 기준으로 JAR 파일을 직접 복사합니다.
COPY --from=build /apps/build/appr-service/build/libs/appr-service-*.jar app.jar
EXPOSE 8085