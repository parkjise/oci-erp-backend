package com.ocic.onerp.tr.md.master.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.md.master.dto.request.DelngAntbkInputDetail2SaveRow;
import com.ocic.onerp.tr.md.master.dto.request.DelngAntbkInputSaveDetail2Request;
import com.ocic.onerp.tr.md.master.dto.request.DelngAntbkInputSearchRequest;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputDetail1Response;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputDetail2Response;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputHeaderResponse;
import com.ocic.onerp.tr.md.master.mapper.DelngAntbkInputMapper;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class DelngAntbkInputService {

    private static final String PROGRAM_ID = "DelngAntbkInput";

    private final DelngAntbkInputMapper delngAntbkInputMapper;
    private final SecurityContextUtils securityContextUtils;
    private final HttpServletRequest httpServletRequest;

    @Transactional(readOnly = true)
    public List<DelngAntbkInputHeaderResponse> selectHeaderList(DelngAntbkInputSearchRequest request) {
        return delngAntbkInputMapper.selectHeaderList(request);
    }

    @Transactional(readOnly = true)
    public List<DelngAntbkInputDetail1Response> selectDetail1List(DelngAntbkInputSearchRequest request) {
        return delngAntbkInputMapper.selectDetail1List(request);
    }

    @Transactional(readOnly = true)
    public List<DelngAntbkInputDetail2Response> selectDetail2List(DelngAntbkInputSearchRequest request) {
        return delngAntbkInputMapper.selectDetail2List(request);
    }

    public void saveDetail2(DelngAntbkInputSaveDetail2Request request) {
        if (request == null || request.getDetail2List() == null || request.getDetail2List().isEmpty()) {
            return;
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String officeId = securityContextUtils.getCurrentOfficeId().orElse("OSE");
        String terminalId = IpUtil.getPublicIp(httpServletRequest);

        for (DelngAntbkInputDetail2SaveRow row : request.getDetail2List()) {
            String rowStatus = row.getRowStatus();
            if (rowStatus == null || rowStatus.isBlank()) {
                continue;
            }

            if (row.getOfficeId() == null || row.getOfficeId().isBlank()) {
                row.setOfficeId(officeId);
            }
            if (row.getUserId() == null || row.getUserId().isBlank()) {
                row.setUserId(userId);
            }
            row.setProgramId(PROGRAM_ID);
            row.setTerminalId(terminalId);
            row.setLastUpdatedBy(userId);

            switch (rowStatus) {
                case "C":
                    row.setCreatedBy(userId);
                    delngAntbkInputMapper.insertDetail2(row);
                    break;
                case "U":
                    delngAntbkInputMapper.updateDetail2(row);
                    break;
                case "D":
                    if (row.getChgId() != null && !row.getChgId().isBlank()) {
                        delngAntbkInputMapper.deleteDetail2(row.getChgId());
                    }
                    break;
                default:
                    break;
            }
        }
    }
}
