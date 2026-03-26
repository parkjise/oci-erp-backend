/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OnerpLangMessage.java
 * 설명        : 다국어 메시지를 관리하는 MyBatis POJO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.message.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OnerpLangMessage implements Serializable {

  private static final long serialVersionUID = 6860839605319220090L;

  private String lang;

  private String msgKey;

  private String msgContents;

  private String msgIconType;

  private String msgButtonType;

  private String createdBy;

  private Date creationDate;

  private String lastUpdatedBy;

  private Date lastUpdateDate;

  private String programId;

  private String terminalId;

}
