/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserSearchRequest.java (system-service)
 * 설명        : 사용자(사원) 검색 요청 DTO (공통 PageRequest 상속)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.user.dto;

import com.ocic.onerp.common.page.PageRequest;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Size;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "사용자(사원) 검색 요청 DTO (페이징 상속)")
public class UserSearchRequest extends PageRequest {

  @Schema(description = "부분 검색용 이름 (부분일치)", example = "홍길동")
  @Size(max = 100)
  private String empName;

  @Schema(description = "부서 코드 또는 명칭", example = "개발팀")
  @Size(max = 100)
  private String department;

  @Schema(description = "회사코드 (내부용)", hidden = true)
  @JsonIgnore
  @Size(max = 20)
  private String officeId;

  @Schema(description = "사용자 코드 (정확 검색)", example = "EMP00123")
  @Size(max = 20)
  private String empCode;

  @Schema(description = "사용 여부 (ALL: 전체, Y: 사용, N: 미사용)", example = "ALL", allowableValues = {"ALL", "Y", "N"})
  private String useYn;

}

