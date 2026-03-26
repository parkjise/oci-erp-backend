package com.ocic.onerp.common.dto.integration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppErpLinkDto {
    private Long formId;
    private String eatKey;
    private String erpTitle;
    private String erpHtml;
    private String erpHtmlM;
    private String fileKey;
    private String isUrgent; // "Y" or "N"
    private String createdBy;
    private String writerName;
    private String officeId;
    private String docId;
}
