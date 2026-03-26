package com.ocic.onerp.tr.notes.notespayable.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotePayableSlipRegistSaveData {

  @JsonIgnore
  private BigDecimal transId;


  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  private String lastUpdatedBy;

  @JsonIgnore
  private String terminalId;

  @JsonIgnore
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  public String getBasicIsoDateStringLastUpdateDate() {
    return this.getLastUpdateDate().format(DateTimeFormatter.BASIC_ISO_DATE);
  }

  @JsonIgnore
  public String getProgramId() {
    return "FCM-SERVICE";
  }

  // ------------------------------

}
