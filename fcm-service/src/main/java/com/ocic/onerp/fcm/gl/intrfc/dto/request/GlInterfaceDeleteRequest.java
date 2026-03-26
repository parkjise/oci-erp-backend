package com.ocic.onerp.fcm.gl.intrfc.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GlInterfaceDeleteRequest {
    private Long slpHeaderId;
    private String commit;
}
