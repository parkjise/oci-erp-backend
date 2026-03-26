package com.ocic.onerp.tr.notes.notesreceivable.dto;

import java.util.Date;

import lombok.Data;

/**
 * 어음 마스터 정보를 관리하는 DTO
 */
@Data
public class NoteMasterDto {
    /** 어음 ID */
    private Long noteReceivableId;
    /** 어음 번호 */
    private String noteReceivableNumber;
    /** 어음 상태 */
    private String noteReceivableStatus;
    /** 사무소 ID */
    private String officeId;
    /** 고객 번호 */
    private String custno;
    /** 통화 */
    private String currency;
    /** 비고 */
    private String remark;
    /** 발행 일자 */
    private Date issueDate;
    /** 만기 일자 */
    private Date matureDate;
    /** 어음 종류 */
    private String noteKind;
    /** 발행인 */
    private String drawer;
    /** 발행 은행 */
    private String drawingBank;
    /** 기초 데이터 업로드 여부 */
    private String basicUpload;
    /** 귀속 부서 (DVS) */
    private String dvs;
    /** 귀속 조직 (ORG_ID) */
    private String orgId;
    /** 전표 헤더 ID */
    private Long transId;
    /** 귀속 부서 코드 */
    private String pssnDept;
    /** 담당자 ID (Attribute 11) */
    private String attribute11;
    /** 담당 부서 ID (Attribute 12) */
    private String attribute12;
}
