/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CredtcardInqirePopupListResponse.java (fcm-service)
 * 설명        : 신용카드 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.02 : LeeSangChan (최초 작성)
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
@Schema(description = "신용카드 조회 팝업 목록 응답 DTO")
public class CredtcardInqirePopupListResponse {

    @Schema(description = "회사코드", example = "OSE")
    private String officeId;

    @Schema(description = "카드번호", example = "1234-5678-9012-3456")
    private String cardNbr;

    @Schema(description = "카드번호(마스킹)", example = "1234-5678-****-3456")
    private String cardNbrMask;

    @Schema(description = "카드별칭", example = "법인카드(홍길동)")
    private String mbrName;

    @Schema(description = "카드회사", example = "SH")
    private String cardCo;

    @Schema(description = "발급일", example = "20240101")
    private String issueDate;

    @Schema(description = "법인카드여부", example = "Y")
    private String cmpyCardYn;

    @Schema(description = "사용여부", example = "Y")
    private String useYn;

    @Schema(description = "최종수정자", example = "admin")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일", example = "20240101")
    private String lastUpdateDate;

    @Schema(description = "소지자", example = "홍길동")
    private String depositer;

    @Schema(description = "공통여부", example = "N")
    private String commonYn;

    @Schema(description = "계정코드", example = "1110101")
    private String accCode;

    @Schema(description = "거래처", example = "10001")
    private String custNo;

    @Schema(description = "거래처명", example = "신한카드")
    private String custName;
}
