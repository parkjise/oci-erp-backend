/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BcncInqirePopupListResponse.java (fcm-service)
 * 설명        : 거래처 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 * - 2025.12.XX : 구시스템 selectCustomerList 참고하여 필드 추가
 */
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "거래처 조회 팝업 목록 응답 DTO")
public class BcncInqirePopupListResponse {

  @Schema(description = "대표사무소", example = "OSE")
  private String officeId;

  @Schema(description = "거래처번호", example = "CUST001")
  private String custno;

  @Schema(description = "거래처명", example = "삼성전자")
  private String custname;

  @Schema(description = "거래처영문명", example = "Samsung Electronics")
  private String custename;

  @Schema(description = "거래처구분", example = "A")
  private String custType;

  @Schema(description = "거래처지역", example = "")
  private String custArea;

  @Schema(description = "거래처분류", example = "")
  private String custClass;

  @Schema(description = "거래처상태", example = "")
  private String custStatus;

  @Schema(description = "지역코드", example = "")
  private String rArea;

  @Schema(description = "대표자명", example = "")
  private String pname;

  @Schema(description = "주민등록번호", example = "")
  private String pidno;

  @Schema(description = "사업자등록번호", example = "")
  private String regtno;

  @Schema(description = "법인등록번호", example = "")
  private String rnnNo;

  @Schema(description = "고유번호", example = "")
  private String binNo;

  @Schema(description = "CIK번호", example = "")
  private String cikNo;

  @Schema(description = "차량번호", example = "")
  private String carno;

  @Schema(description = "우편번호", example = "")
  private String zipcode;

  @Schema(description = "주소", example = "")
  private String addr;

  @Schema(description = "상세주소", example = "")
  private String paddr;

  @Schema(description = "팩스번호", example = "")
  private String fax;

  @Schema(description = "업태", example = "")
  private String uptae;

  @Schema(description = "종목", example = "")
  private String jong;

  @Schema(description = "개업일자", example = "")
  private String odate;

  @Schema(description = "시작일자", example = "")
  private String sdate;

  @Schema(description = "계약일자", example = "")
  private String engage;

  @Schema(description = "계약종료일자", example = "")
  private String cdate;

  @Schema(description = "할인율", example = "")
  private String discount;

  @Schema(description = "담당자", example = "")
  private String charger;

  @Schema(description = "업종", example = "")
  private String business;

  @Schema(description = "사업장주소", example = "")
  private String baddr;

  @Schema(description = "상위거래처번호", example = "")
  private String pcustno;

  @Schema(description = "종료일자", example = "")
  private String eidate;

  @Schema(description = "은행", example = "")
  private String bank;

  @Schema(description = "은행명", example = "우리은행")
  private String bankName;

  @Schema(description = "배송담당자", example = "")
  private String dman;

  @Schema(description = "연매출", example = "")
  private String ysale;

  @Schema(description = "취급품목", example = "")
  private String handle;

  @Schema(description = "기타", example = "")
  private String other;

  @Schema(description = "월매출", example = "")
  private String msale;

  @Schema(description = "신용도", example = "")
  private String credit;

  @Schema(description = "담보능력", example = "")
  private String mpower;

  @Schema(description = "차량", example = "")
  private String car;

  @Schema(description = "기타2", example = "")
  private String etc;

  @Schema(description = "개점일자", example = "")
  private String openstn;

  @Schema(description = "비고1", example = "")
  private String dscr1;

  @Schema(description = "비고2", example = "")
  private String dscr2;

  @Schema(description = "비고3", example = "")
  private String dscr3;

  @Schema(description = "비고4", example = "")
  private String dscr4;

  @Schema(description = "전화번호", example = "")
  private String tel;

  @Schema(description = "결제방법", example = "")
  private String method;

  @Schema(description = "거래처구분코드", example = "A")
  private String custnoGb;

  @Schema(description = "거래처구분명", example = "매출거래처")
  private String custnoGbName;

  @Schema(description = "사업자등록번호구분", example = "")
  private String regtnoGb;

  @Schema(description = "종료구분", example = "")
  private String endGb;

  @Schema(description = "수요유형", example = "")
  private String demdType;

  @Schema(description = "국가코드", example = "")
  private String ntnlCde;

  @Schema(description = "통화단위", example = "")
  private String currUnit;

  @Schema(description = "결제조건", example = "")
  private String stlmTerm;

  @Schema(description = "결제조건(AR)", example = "")
  private String stlmTermAr;

  @Schema(description = "계좌번호", example = "")
  private String acctNbr;

  @Schema(description = "부가세유형", example = "")
  private String vatType;

  @Schema(description = "부가세유형2", example = "")
  private String vatType2;

  @Schema(description = "사용여부", example = "Y")
  private String useYno;

  @Schema(description = "수출신고여부", example = "")
  private String gbocexpnYno;

  @Schema(description = "판매구분", example = "")
  private String saleGb;

  @Schema(description = "예금주", example = "")
  private String depositor;

  @Schema(description = "특약", example = "")
  private String tuk;

  @Schema(description = "부서코드", example = "")
  private String dpart;

  @Schema(description = "부서명", example = "")
  private String dname;

  @Schema(description = "직책", example = "")
  private String dtitle;

  @Schema(description = "구매구분", example = "")
  private String purGb;

  @Schema(description = "사용자ID", example = "")
  private String userId;

  @Schema(description = "작업일자", example = "")
  private String wrkDate;

  @Schema(description = "청명", example = "")
  private String chengName;

  @Schema(description = "계좌번호1", example = "")
  private String acctNum1;

  @Schema(description = "계좌번호2", example = "")
  private String acctNum2;

  @Schema(description = "계좌번호3", example = "")
  private String acctNum3;

  @Schema(description = "화폐단위", example = "KRW")
  private String currency;

  @Schema(description = "영업담당자", example = "")
  private String salesMan;

  @Schema(description = "이메일", example = "")
  private String emailId;
}
