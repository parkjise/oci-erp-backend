package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerInfoResponse {
    private String method;
    private String forward;
    private String custname;
}
