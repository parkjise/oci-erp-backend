/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApproveEdimHtmlService.java (system-service)
 * 설명        : 전자결재(EDIM) 레이아웃 HTML 조립 서비스. 레이아웃 행과 데이터로 최종 HTML 문자열 생성.
 * 변경이력    :
 * - 2025.02.03 : 전자결재 HTML 조립 (auth-service에서 system-service로 이전)
 */
package com.ocic.onerp.system.approve.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.system.approve.dto.ApprovalBuildHtmlRequest;
import com.ocic.onerp.system.approve.dto.ApprovalBuildHtmlResponse;
import com.ocic.onerp.system.approve.dto.ApproveLayoutRowDto;
import com.ocic.onerp.system.approve.mapper.ApprovalLayoutMapper;

@Service
public class ApprovalEdimHtmlService {

  private static final Pattern TEMPLATE_PATTERN = Pattern.compile("\\[([^\\]]+)\\]");

  private final ApprovalLayoutMapper approveLayoutMapper;

  public ApprovalEdimHtmlService(ApprovalLayoutMapper approveLayoutMapper) {
    this.approveLayoutMapper = approveLayoutMapper;
  }

  /**
   * 전자결재 HTML 조립 진입점. 서비스에서 레이아웃 조회 후 데이터로 최종 HTML 생성.
   */
  public ApprovalBuildHtmlResponse buildHtml(ApprovalBuildHtmlRequest request) {
    List<ApproveLayoutRowDto> rows = approveLayoutMapper.selectApproveLayout(
        request.getAsMcfCode1(),
        request.getAsMcfCode2());
    if (CollectionUtils.isEmpty(rows)) {
      throw new OnerpBizException(
          "결재 레이아웃을 찾을 수 없습니다. (CODE1=" + request.getAsMcfCode1()
              + ", CODE2=" + request.getAsMcfCode2() + ")");
    }
    String html = buildLayoutHtml(rows, request);
    return new ApprovalBuildHtmlResponse(html);
  }

  /**
   * 템플릿 문자열에서 [KEY] 를 data의 대문자 키 값으로 치환.
   */
  public String replaceTemplate(String template, Map<String, Object> data) {
    if (template == null) {
      return "";
    }
    Matcher m = TEMPLATE_PATTERN.matcher(template);
    StringBuffer sb = new StringBuffer();
    while (m.find()) {
      String key = m.group(1).trim().toUpperCase();
      Object val = data != null ? data.get(key) : null;
      m.appendReplacement(sb, Matcher.quoteReplacement(toReplaceValue(val)));
    }
    m.appendTail(sb);
    return sb.toString();
  }

  private String toReplaceValue(Object value) {
    if (value == null) {
      return "";
    }
    if (value instanceof String) {
      String s = (String) value;
      return s.trim().isEmpty() ? "" : s;
    }
    return String.valueOf(value);
  }

  private String getLayoutExec(List<ApproveLayoutRowDto> rows, String by, String value) {
    if (rows == null || value == null) {
      return "";
    }
    String v = value.toUpperCase();
    for (ApproveLayoutRowDto r : rows) {
      String key = "NAME".equals(by)
          ? (r.getMcfCodeName() != null ? r.getMcfCodeName().toUpperCase() : "")
          : (r.getMcfCodeId() != null ? r.getMcfCodeId().toUpperCase() : "");
      if (v.equals(key)) {
        return r.getMcfExec() != null ? r.getMcfExec() : "";
      }
    }
    return "";
  }

  private String buildLayoutHtml(List<ApproveLayoutRowDto> layoutRows,
      ApprovalBuildHtmlRequest params) {
    String style = getLayoutExec(layoutRows, "NAME", "STYLE");
    String header = getLayoutExec(layoutRows, "NAME", "HEADER");
    String title = getLayoutExec(layoutRows, "NAME", "TITLE");
    String detail = getLayoutExec(layoutRows, "NAME", "DETAIL");
    String footer = getLayoutExec(layoutRows, "NAME", "FOOTER");
    String sub = getLayoutExec(layoutRows, "NAME", "SUB");
    String detail1 = getLayoutExec(layoutRows, "ID", "DETAIL1");
    String detail2 = getLayoutExec(layoutRows, "ID", "DETAIL2");
    String detail3 = getLayoutExec(layoutRows, "ID", "DETAIL3");
    String group = getLayoutExec(layoutRows, "NAME", "GROUPHEADER");
    String group2 = getLayoutExec(layoutRows, "NAME", "GROUPHEADER2");
    String groupdetail = getLayoutExec(layoutRows, "NAME", "GROUPDETAIL");
    String groupdetailsum = getLayoutExec(layoutRows, "NAME", "GROUPDETAILSUM");

    List<Map<String, Object>> detailData = params.getJsonDetailData();
    String convertDetail1 = detailData == null ? detail1 : joinRows(detail1, detailData);
    String convertDetail2 = detailData == null ? detail2 : joinRows(detail2, detailData);
    String convertDetail3 = detailData == null ? detail3 : joinRows(detail3, detailData);
    String convertDetail = detailData == null ? detail : joinRows(detail, detailData);
    String convertTitle = params.getJsonTitleData() == null ? title
        : replaceTemplate(title, params.getJsonTitleData());
    String convertHeader = params.getJsonHeaderData() == null ? header
        : replaceTemplate(header, params.getJsonHeaderData());
    String convertFooter = params.getJsonFooterData() == null ? footer
        : replaceTemplate(footer, params.getJsonFooterData());
    String convertSub = params.getJsonSubData() == null ? sub
        : joinRows(sub, params.getJsonSubData());

    List<Map<String, Object>> group2Data = params.getJsonGroup2Data();
    // group2Data 없을 때는 빈 문자열로 치환 (지급처리일괄결재 등 GROUPHEADER2 미사용 양식 대응)
    String convertGroup2 = (group2Data == null || group2Data.isEmpty())
        ? ""
        : joinRows(group2, group2Data);

    List<Map<String, Object>> group1Data = params.getJsonGroup1Data();
    List<Map<String, Object>> groupDetailData = params.getJsonGroupDetailData();
    // 레거시와 동일: GROUPDETAILSUM 템플릿으로 행 렌더링 또는 이미 렌더된 문자열 목록 사용
    List<String> groupDetailSumStrings = params.getJsonGroupDetailSumRows() != null
        && !params.getJsonGroupDetailSumRows().isEmpty()
        ? mapRowsWithTemplate(groupdetailsum, params.getJsonGroupDetailSumRows())
        : (params.getJsonGroupDetailSumData() != null ? params.getJsonGroupDetailSumData()
            : Collections.emptyList());

    // group1Data·groupDetailData만 있으면 그룹 섹션 조립 (group2Data 없어도 진행, convertGroup2는 위에서 "" 처리)
    String convertGroup;
    if (group1Data == null || groupDetailData == null) {
      convertGroup = group;
    } else {
      convertGroup = buildGroupSection(group, group2, groupdetail, group1Data, group2Data,
          groupDetailData, groupDetailSumStrings, convertGroup2);
    }

    String layout = getLayoutExec(layoutRows, "NAME", "LAYOUT");
    if (layout == null) {
      layout = "";
    }
    layout = layout
        .replace("[style.style]", style != null ? style : "")
        .replace("[title.header]", convertTitle != null ? convertTitle : "")
        .replace("[header.header]", convertHeader != null ? convertHeader : "")
        .replace("[detail.detail]", convertDetail != null ? convertDetail : "")
        .replace("[sub.sub]", convertSub != null ? convertSub : "")
        .replace("[detail1.detail]", convertDetail1 != null ? convertDetail1 : "")
        .replace("[detail2.detail]", convertDetail2 != null ? convertDetail2 : "")
        .replace("[detail3.detail]", convertDetail3 != null ? convertDetail3 : "")
        .replace("[detail.detail.2]", convertGroup != null ? convertGroup : "")
        .replace("[footer.footer]", convertFooter != null ? convertFooter : "");

    return layout;
  }

  private String joinRows(String template, List<Map<String, Object>> rows) {
    if (template == null || rows == null) {
      return "";
    }
    StringBuilder sb = new StringBuilder();
    for (Map<String, Object> row : rows) {
      sb.append(replaceTemplate(template, row));
    }
    return sb.toString();
  }

  /**
   * 템플릿을 각 행에 적용한 결과 문자열 목록 반환 (레거시 replaceTemplate(groupdetailsum, row) per row).
   */
  private List<String> mapRowsWithTemplate(String template, List<Map<String, Object>> rows) {
    if (template == null || rows == null || rows.isEmpty()) {
      return Collections.emptyList();
    }
    List<String> result = new ArrayList<>(rows.size());
    for (Map<String, Object> row : rows) {
      result.add(replaceTemplate(template, row));
    }
    return result;
  }

  private String buildGroupSection(String group, String group2Tmpl, String groupdetailTmpl,
      List<Map<String, Object>> group1Data, List<Map<String, Object>> group2Data,
      List<Map<String, Object>> groupDetailData, List<String> sumData,
      String convertGroup2) {
    StringBuilder convertGroupSb = new StringBuilder();
    for (Map<String, Object> row : group1Data) {
      String rowStr = replaceTemplate(group, row);
      convertGroupSb.append(rowStr.replace("GROUP.HEADER2", convertGroup2 != null ? convertGroup2 : ""));
    }
    String resultGroup = convertGroupSb.toString();

    if (groupDetailData == null || groupDetailData.isEmpty()) {
      return resultGroup;
    }

    List<Map<String, Object>> gd = groupDetailData;
    StringBuilder convertGroupDetail = new StringBuilder();
    int len = gd.size();
    for (int i = 0; i < len; i++) {
      Map<String, Object> row = gd.get(i);
      convertGroupDetail.append(replaceTemplate(groupdetailTmpl, row));

      boolean isLast = i == len - 1
          || !equalsGroupFlag(row, gd.get(i + 1));

      if (isLast) {
        String detailBlock = convertGroupDetail.toString().replace("undefined", "");
        if (sumData != null && !sumData.isEmpty()) {
          Object f1 = row.get("GROUP_FLAG1");
          int grpSumIdx = (f1 instanceof Number) ? ((Number) f1).intValue() - 1 : 0;
          if (grpSumIdx >= 0 && grpSumIdx < sumData.size()) {
            detailBlock += sumData.get(grpSumIdx);
          }
        }
        resultGroup = resultGroup.replaceFirst(
            Pattern.quote("detail.detail"),
            Matcher.quoteReplacement(detailBlock));
        convertGroupDetail.setLength(0);
      }
    }
    return resultGroup;
  }

  private boolean equalsGroupFlag(Map<String, Object> a, Map<String, Object> b) {
    Object a1 = a.get("GROUP_FLAG1");
    Object a2 = a.get("GROUP_FLAG2");
    Object b1 = b.get("GROUP_FLAG1");
    Object b2 = b.get("GROUP_FLAG2");
    return Objects.equals(a1, b1) && Objects.equals(a2, b2);
  }
}
