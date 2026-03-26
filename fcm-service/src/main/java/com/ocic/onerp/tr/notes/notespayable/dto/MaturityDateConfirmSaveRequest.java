/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MaturityDateConfirmSaveRequest.java (fcm-service)
 * 설명        : 만기일자확정 입력 저장 요청 DTO
 * 변경이력    :
 * - 2026.03.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * 만기일자확정 입력 - 저장 요청 DTO
 *
 * <pre>
 * 저장 항목:
 *   - notePayableId          : 지급어음 ID (기본키, 필수)
 *   - matureDateConfirm      : 만기일자확정 여부 (Y/N)
 *   - matureDate             : 수정후 만기일자 (yyyymmdd)
 * </pre>
 */
@Getter
@Setter
public class MaturityDateConfirmSaveRequest {

    /**
     * 저장 대상 지급어음 목록
     * (변경된 행만 전송, matureDateConfirm 또는 matureDate 변경 시)
     */
    @NotNull(message = "저장 목록은 필수입니다.")
    private List<MaturityDateConfirmItemRequest> list;

    /**
     * 만기일자확정 저장 항목 내부 DTO
     */
    @Getter
    @Setter
    public static class MaturityDateConfirmItemRequest {

        /** 지급어음 ID (기본키) */
        @NotNull(message = "지급어음 ID는 필수입니다.")
        private Long notePayableId;

        /**
         * 만기일자확정 여부
         * Y: 확정 (등록)
         * N: 미확정 (취소)
         */
        private String matureDateConfirm;

        /** 수정후 만기일자 (날짜 문자열, yyyymmdd) */
        private String matureDate;

        /** 최종수정자 (서비스에서 자동 세팅) */
        private String lastUpdatedBy;
    }
}
