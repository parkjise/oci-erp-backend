package com.ocic.onerp.fcm.gl.slip.util;

import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistDetailResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistHderResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.List;

@Component
public class SlipHtmlGenerator {

    public String generateSlipHtml(SlipRegistHderResponse header, List<SlipRegistDetailResponse> details) {
        StringBuilder sb = new StringBuilder();
        DecimalFormat df = new DecimalFormat("#,###");

        sb.append("<div style='font-family: Arial, sans-serif; font-size: 14px;'>");

        // Header Info
        sb.append("<h3>[전표 기본정보]</h3>");
        sb.append(
                "<table style='width: 100%; border-collapse: collapse; border: 1px solid #ddd; margin-bottom: 20px;'>");
        sb.append("<tr>");
        sb.append(
                "<th style='background-color: #f2f2f2; border: 1px solid #ddd; padding: 8px; text-align: left; width: 15%;'>전표번호</th>");
        sb.append("<td style='border: 1px solid #ddd; padding: 8px;'>").append(header.getGlSlipNo()).append("</td>");
        sb.append(
                "<th style='background-color: #f2f2f2; border: 1px solid #ddd; padding: 8px; text-align: left; width: 15%;'>작성일자</th>");
        sb.append("<td style='border: 1px solid #ddd; padding: 8px;'>").append(header.getCreationDate())
                .append("</td>");
        sb.append("</tr>");
        sb.append("<tr>");
        sb.append(
                "<th style='background-color: #f2f2f2; border: 1px solid #ddd; padding: 8px; text-align: left;'>작성부서</th>");
        sb.append("<td style='border: 1px solid #ddd; padding: 8px;'>").append(header.getMakerDeptName())
                .append("</td>");
        sb.append(
                "<th style='background-color: #f2f2f2; border: 1px solid #ddd; padding: 8px; text-align: left;'>작성자</th>");
        sb.append("<td style='border: 1px solid #ddd; padding: 8px;'>").append(header.getMakerName()).append("</td>");
        sb.append("</tr>");
        sb.append("<tr>");
        sb.append(
                "<th style='background-color: #f2f2f2; border: 1px solid #ddd; padding: 8px; text-align: left;'>적요</th>");
        sb.append("<td colspan='3' style='border: 1px solid #ddd; padding: 8px;'>").append(header.getDescription())
                .append("</td>");
        sb.append("</tr>");
        sb.append("</table>");

        // Detail Info
        sb.append("<h3>[전표 상세내역]</h3>");
        sb.append("<table style='width: 100%; border-collapse: collapse; border: 1px solid #ddd;'>");
        sb.append("<tr style='background-color: #f2f2f2;'>");
        sb.append("<th style='border: 1px solid #ddd; padding: 8px; text-align: center; width: 5%;'>No</th>");
        sb.append("<th style='border: 1px solid #ddd; padding: 8px; text-align: center; width: 10%;'>구분</th>");
        sb.append("<th style='border: 1px solid #ddd; padding: 8px; text-align: center; width: 20%;'>계정과목</th>");
        sb.append("<th style='border: 1px solid #ddd; padding: 8px; text-align: center; width: 25%;'>적요</th>");
        sb.append("<th style='border: 1px solid #ddd; padding: 8px; text-align: center; width: 15%;'>차변</th>");
        sb.append("<th style='border: 1px solid #ddd; padding: 8px; text-align: center; width: 15%;'>대변</th>");
        sb.append("</tr>");

        if (details != null) {
            int seq = 1;
            BigDecimal totalDr = BigDecimal.ZERO;
            BigDecimal totalCr = BigDecimal.ZERO;

            for (SlipRegistDetailResponse detail : details) {
                sb.append("<tr>");
                sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: center;'>").append(seq++)
                        .append("</td>");
                sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: center;'>")
                        .append(detail.getDrCrType().equals("D") ? "차변" : "대변").append("</td>");
                sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: center;'>")
                        .append(detail.getAccName()).append("</td>");
                sb.append("<td style='border: 1px solid #ddd; padding: 8px;'>").append(detail.getRem()).append("</td>");

                BigDecimal amt = detail.getOccurAmt() != null ? new BigDecimal(detail.getOccurAmt()) : BigDecimal.ZERO;
                if ("D".equals(detail.getDrCrType())) {
                    sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: right;'>")
                            .append(df.format(amt)).append("</td>");
                    sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: right;'></td>");
                    totalDr = totalDr.add(amt);
                } else {
                    sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: right;'></td>");
                    sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: right;'>")
                            .append(df.format(amt)).append("</td>");
                    totalCr = totalCr.add(amt);
                }
                sb.append("</tr>");
            }

            // Total Row
            sb.append("<tr style='background-color: #f9f9f9; font-weight: bold;'>");
            sb.append("<td colspan='4' style='border: 1px solid #ddd; padding: 8px; text-align: center;'>합계</td>");
            sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: right;'>")
                    .append(df.format(totalDr)).append("</td>");
            sb.append("<td style='border: 1px solid #ddd; padding: 8px; text-align: right;'>")
                    .append(df.format(totalCr)).append("</td>");
            sb.append("</tr>");
        }

        sb.append("</table>");
        sb.append("</div>");

        return sb.toString();
    }
}
