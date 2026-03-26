package com.ocic.onerp.fcm.ar.receipt.dto.request;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "수금 결재 상신 Request")
public class ReceiptApprovalRequest {
    @Schema(description = "수금 ID 목록")
    private List<Long> receiptIdList;
}
