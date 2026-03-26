package com.ocic.onerp.fcm.gl.intrfc.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GlInterfaceImportRequest {
    private String jobId;
    private String delIfTable;
    private String commit;
}
