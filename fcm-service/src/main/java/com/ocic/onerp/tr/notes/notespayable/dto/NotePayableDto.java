package com.ocic.onerp.tr.notes.notespayable.dto;

import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 지급어음 마스터 정보를 관리하는 DTO
 */
@Data
public class NotePayableDto {
    /** 지급어음 ID */
    private Long notePayableId;
    /** 지급어음 번호 */
    private String notePayableNumber;
    /** 사무소 ID */
    private String officeId;
    /** 어음 종류 */
    private String noteKind;
    /** 거래처 번호 */
    private String custno;
    /** 통화 */
    private String currency;
    /** 발행 금액 */
    private BigDecimal issueAmount;
    /** 발행 일자 */
    private Date issueDate;
    /** 만기 일자 */
    private Date matureDate;
    /** 결제 일자 (VALUE_DATE) */
    private Date valueDate;
    /** 전산 전표 헤더 ID */
    private Long transId;
    /** 지급 마스터 ID */
    private Long paymentId;
    /** 기초 데이터 업로드 여부 */
    private String basicUpload;
    /** 비고 */
    private String remark;
    /** 어음 상태 */
    private String noteStatus;
    /** 귀속 부서 코드 (PSSN_DEPT) */
    private String pssnDept;
    /** 귀속 부서 (DVS) */
    private String dvs;
    /** 귀속 조직 (ORG_ID) */
    private String orgId;
    /** 결제 은행 코드 (CLEARING_BANK) */
    private String clearingBank;
    /** 은행 계좌 번호 (Attribute 1) */
    private String attribute1;
    /** 차변 계정 코드 (Attribute 10) */
    private String attribute10;
    /** 기타 속성6 (배치 ID 등) */
    private String attribute6;
}
