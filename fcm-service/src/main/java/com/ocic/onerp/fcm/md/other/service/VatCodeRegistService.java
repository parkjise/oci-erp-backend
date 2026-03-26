package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.VatCodeRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.VatCodeRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.VatCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.VatCodeRegistListResponse;
import com.ocic.onerp.fcm.md.other.mapper.VatCodeRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VatCodeRegistService {

    private final VatCodeRegistMapper vatCodeRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    @Transactional(readOnly = true)
    public List<VatCodeRegistListResponse> selectVatCodeRegistList(VatCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
        }

        return vatCodeRegistMapper.selectVatCodeRegistList(request);
    }

    /**
     * 부가세코드등록 저장(생성/수정/삭제)
     */
    @Transactional(readOnly = false)
    public void saveVatCodeRegist(
            HttpServletRequest req,
            VatCodeRegistSaveRequest request) {

        if (request == null|| request.getData().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String user = getCurrentUser();
        String ip = IpUtil.getPublicIp(req);

        for (VatCodeRegistData data : request.getData()) {
            data.setLastUpdatedBy(user);
            data.setTerminalId(ip);

            switch (data.getRowStatus()) {
                case "C":
                    vatCodeRegistMapper.insertVatCodeRegist(data);
                    break;
                case "U":
                    vatCodeRegistMapper.updateVatCodeRegist(data);
                    break;
                case "D":
                    vatCodeRegistMapper.deleteVatCodeRegist(data);
                    break;
                default:
                    throw new OnerpBizException(ErrorCode.INVALID_INPUT);
            }
        }
    }

    protected String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode()
                .orElse("SYSTEM");
    }

}
