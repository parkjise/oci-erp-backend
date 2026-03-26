package com.ocic.onerp.tr.notes.notesreceivable.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipRegistResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipRegistSaveRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipRegistSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.service.NoteReceivableSlipRegistService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "받을어음 전표등록 API", description = "받을어음 전표등록 조회 API")
@Slf4j
@RestController
@RequestMapping("/fcm/tr/notes/notesreceivable/note-slip-regist")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class NoteReceivableSlipRegistController {

    private final NoteReceivableSlipRegistService noteReceivableSlipRegistService;

    @Operation(summary = "받을어음 전표등록 목록 조회", description = "검색 조건(결제/부도/반환, 처리/취소)에 맞는 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<NoteReceivableSlipRegistResponse>>> selectNoteSlipRegistList(
            @Valid @RequestBody NoteReceivableSlipRegistSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(noteReceivableSlipRegistService.selectNoteSlipRegistList(request)));
    }

    @Operation(summary = "받을어음 전표등록 저장", description = "선택된 받을어음 건을 처리/취소 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveNoteSlipRegist(
            @Valid @RequestBody NoteReceivableSlipRegistSaveRequest request,
            HttpServletRequest httpServletRequest) {
        noteReceivableSlipRegistService.saveNoteSlipRegist(request, httpServletRequest);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
