/*
 * 프로젝트 명  : ONERP
 * 파일 명     : IpUtil.java (common-lib)
 * 설명        : HttpServletRequest로부터 외부 IP 주소를 읽어오는 유틸리티.
 * 변경이력    :
 * - 2025.12.05 : 윤동수 (최초작성)
 */
package com.ocic.onerp.common.util;

import jakarta.servlet.http.HttpServletRequest;

public class IpUtil {

  private static final String HEADER_X_FORWARDED_FOR = "X-Forwarded-For";
  private static final String HEADER_X_AUTH_LOCAL_ADDRESS = "X-Auth-Local-Address";
  private static final String IP_V6_LOOPBACK = "0:0:0:0:0:0:0:1";
  private static final String IP_V4_LOOPBACK = "127.0.0.1";

  public static String getLocalIp(HttpServletRequest request) {
    String localIp = request.getHeader(HEADER_X_AUTH_LOCAL_ADDRESS);

    if (localIp == null) {
      localIp = request.getRemoteAddr();
    } else {
      localIp = getFirstIpFromCommas(localIp);
    }
    if (IP_V6_LOOPBACK.equals(localIp)) {
      localIp = IP_V4_LOOPBACK;
    }
    return localIp;
  }

  public static String getPublicIp(HttpServletRequest request) {
    // proxy (ALB) 를 통한 경우 header 의 X-FORWARDED-FOR 를 사용하고,
    String publicIp = request.getHeader(HEADER_X_FORWARDED_FOR);

    // X-FORWARDED-FOR 가 없으면 request.getRemoteAddr() 을 사용함
    if (publicIp == null) {
      publicIp = request.getRemoteAddr();
    } else {
      publicIp = getFirstIpFromCommas(publicIp);
    }
    if (IP_V6_LOOPBACK.equals(publicIp)) {
      publicIp = IP_V4_LOOPBACK;
    }
    return publicIp;
  }

  private static String getFirstIpFromCommas(final String publicIp) {
    String[] strings = publicIp.split(",");
    return strings[0].trim();
  }
}
