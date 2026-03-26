/*
 * 프로젝트 명  : ONERP
 * 파일 명     : Employee.java (auth-service)
 * 설명        : 직원(Employee) 정보를 담는 모델 객체
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
  private String officeId;
  private String empCode;
  private String empName;
  private String deptCode;
  private String password;
  private String acpayRole;
  private String purreqRole;
  private String insapRole;
  private String brchId;
  private String brchRole;
  private String empyId;
  private String superUserFlag;
  private String poAprovRole;
  private String empAbbName;
  private String divisionRole;
  private String useYn;
  private String handle;
  private String ysale;
  private String dayYsale;
  private String customerRole;
  private String insaDeptChgYn;
  private String slryPassword;
  private Date passwordDate;
  private String lockYn;
  private String magamTag;
  private Date startDate;
  private Date endDate;
  private String shipCustno;
  private String subinv;
  private String emailId;
  private String emailReceiveYn;
  private String pstnCde;
  private String workPlace;
  private String purkpoRole;
  private String changeYn;
  private String buyerYn;
  private String pwInit;
  private String subOrgId;
  private String orgId;
  private String woAcceptYn;
  private String createdBy;
  private Date creationDate;
  private String lastUpdatedBy;
  private Date lastUpdateDate;
  private String programId;
  private String terminalId;
  private String themeType;
  private String langType;
  private String mainType;
  private Integer empImgId;
  /**
   * <pre>
   * 1. MethodName : getUsername
   * 2. Description: Spring Security의 UserDetails 인터페이스를 위한 메소드 (주로 사용자 ID를 반환)
   * </pre>
   * 
   * @return 사원 코드
   */
  public String getUsername() {
    return this.empCode;
  }
}
