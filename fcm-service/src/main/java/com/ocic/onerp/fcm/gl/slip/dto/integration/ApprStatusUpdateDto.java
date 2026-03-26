package com.ocic.onerp.fcm.gl.slip.dto.integration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApprStatusUpdateDto {
    private Long docId;
    private String status; // "3": Approved, "4": Rejected
    private String slpHeaderId; // Was key1
}
