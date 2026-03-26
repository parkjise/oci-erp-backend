/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcnutNoInqirePopupListResponse.java (fcm-service)
 * 설명        : 계좌번호 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "계좌번호 조회 팝업 목록 응답 DTO")
public class AcnutNoInqirePopupListResponse {

    @Schema(description = "회사코드", example = "1000")
    private String officeId;

    @Schema(description = "은행코드", example = "004")
    private String bankCode;

    @Schema(description = "순번", example = "1")
    private String seq;

    @Schema(description = "은행명", example = "국민은행")
    private String bankName;

    @Schema(description = "지점명", example = "강남지점")
    private String bankRgnName;

    @Schema(description = "계좌번호", example = "123-456-789")
    private String accNbr;

    @Schema(description = "계정코드", example = "1110000")
    private String accCode;

    @Schema(description = "사용자ID", example = "admin")
    private String userId;

    @Schema(description = "작업일자", example = "20251222")
    private String wrkDate;

    @Schema(description = "계좌명", example = "운영계좌")
    private String accNbrName;

    @Schema(description = "계좌코드", example = "ACC001")
    private String accNbrCode;

    @Schema(description = "통화", example = "KRW")
    private String currency;

    @Schema(description = "조직ID", example = "ORG001")
    private String orgId;

    @Schema(description = "구분", example = "1")
    private String dvs;
}
