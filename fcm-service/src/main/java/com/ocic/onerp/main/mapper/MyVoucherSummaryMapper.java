/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MyVoucherSummaryMapper.java (fcm-service)
 * 설명        : 홈 나의 전표현황 집계 MyBatis Mapper
 */
package com.ocic.onerp.main.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.main.dto.MyVoucherStatRow;
import com.ocic.onerp.main.dto.MyVoucherSummaryParam;

@Mapper
public interface MyVoucherSummaryMapper {

  /**
   * 전표(ACACKSLPH) + 전자결재 문서(ONERP_APP_DOCUMENT) 기준 월초~당일 집계
   */
  List<MyVoucherStatRow> selectMyVoucherSummary(MyVoucherSummaryParam param);
}
