package com.ocic.onerp.tr.notes.notesreceivable.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistLeftResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistRightResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistRightSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistSaveRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistSaveRequest.DshnrRepayRegistSaveItem;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.mapper.DshnrRepayRegistMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DshnrRepayRegistService {

    private final SecurityContextUtils securityContextUtils;
    private final DshnrRepayRegistMapper dshnrRepayRegistMapper;

    @Transactional(readOnly = true)
    public List<DshnrRepayRegistLeftResponse> selectLeftList(DshnrRepayRegistSearchRequest request) {
        if (request == null || isBlank(request.getAsOfficeId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        if (isBlank(request.getAsDishonorYmFr()) || isBlank(request.getAsDishonorYmTo())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        request.setAsNoteNo(isBlank(request.getAsNoteNo()) ? "%" : request.getAsNoteNo());
        request.setAsCustno(isBlank(request.getAsCustno()) ? "%" : request.getAsCustno());
        return dshnrRepayRegistMapper.selectLeftList(request);
    }

    @Transactional(readOnly = true)
    public List<DshnrRepayRegistRightResponse> selectRightList(DshnrRepayRegistRightSearchRequest request) {
        if (request == null || request.getAsNoteReceivableId() == null || request.getAsNoteReceivableId() <= 0L) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return dshnrRepayRegistMapper.selectRightList(request.getAsNoteReceivableId());
    }

    @Transactional
    public void save(DshnrRepayRegistSaveRequest request) {
        if (request == null || isBlank(request.getAsOfficeId()) || request.getAsNoteReceivableId() == null
                || request.getAsNoteReceivableId() <= 0L || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String currentUser = securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");
        int processedCount = 0;
        for (DshnrRepayRegistSaveItem item : request.getList()) {
            if (item == null || isBlank(item.getRowStatus())) {
                continue;
            }

            String rowStatus = item.getRowStatus().trim().toUpperCase();
            switch (rowStatus) {
                case "C":
                    validateRepayItem(item);
                    item.setNoteRepayId(dshnrRepayRegistMapper.selectNextNoteRepayId());
                    dshnrRepayRegistMapper.insertRepay(item, request.getAsOfficeId(), request.getAsNoteReceivableId(), currentUser);
                    processedCount++;
                    break;
                case "U":
                    if (item.getNoteRepayId() == null || item.getNoteRepayId() <= 0L) {
                        throw new OnerpBizException("수정할 부도변제 ID가 없습니다.");
                    }
                    validateRepayItem(item);
                    dshnrRepayRegistMapper.updateRepay(item, currentUser);
                    processedCount++;
                    break;
                case "D":
                    if (item.getNoteRepayId() == null || item.getNoteRepayId() <= 0L) {
                        continue;
                    }
                    dshnrRepayRegistMapper.deleteRepay(item.getNoteRepayId());
                    processedCount++;
                    break;
                default:
                    break;
            }
        }

        if (processedCount == 0) {
            throw new OnerpBizException("저장할 변경 내역이 없습니다.");
        }

        dshnrRepayRegistMapper.updateNoteReceivableStatus(request.getAsNoteReceivableId());
    }

    private void validateRepayItem(DshnrRepayRegistSaveItem item) {
        if (isBlank(item.getRepayDate())) {
            throw new OnerpBizException("변제일은 필수입니다.");
        }
        if (isBlank(item.getRepayType())) {
            throw new OnerpBizException("타입은 필수입니다.");
        }
        if (isBlank(item.getAccountCode())) {
            throw new OnerpBizException("계정코드는 필수입니다.");
        }
        if (item.getRepayAmt() == null || item.getRepayAmt() <= 0L) {
            throw new OnerpBizException("변제금액은 0보다 커야 합니다.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
