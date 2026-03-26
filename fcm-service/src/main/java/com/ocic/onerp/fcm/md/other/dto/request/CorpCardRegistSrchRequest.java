package com.ocic.onerp.fcm.md.other.dto.request;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "법인카드등록 조회 요청 DTO")


public class CorpCardRegistSrchRequest {

    @Schema(description = "사무소 ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "카드번호", example = "0000134201")
    private String asCardNbr;

    @Schema(description = "소지자명", example = "홍길동")
    private String asDepositer;

    @Schema(description = "사용여부", example = "Y")
    private String asUseYn;


}
