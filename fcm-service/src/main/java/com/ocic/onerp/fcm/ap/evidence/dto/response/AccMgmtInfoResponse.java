package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccMgmtInfoResponse {
    private String accMgmtNbr1Opt;
    private String accMgmtNbr1Type;
    private String accMgmtNbr2Opt;
    private String accMgmtNbr2Type;
}
