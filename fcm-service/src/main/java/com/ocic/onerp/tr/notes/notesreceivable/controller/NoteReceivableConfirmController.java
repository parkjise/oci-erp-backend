package com.ocic.onerp.tr.notes.notesreceivable.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmSaveRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableConfirmSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.service.NoteReceivableConfirmService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "받을어음 확정 API", description = "받을어음 확정 조회/저장 API")
@Slf4j
@RestController
@RequestMapping("/fcm/tr/notes/notesreceivable/note-confirm")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class NoteReceivableConfirmController {

    private final NoteReceivableConfirmService noteReceivableConfirmService;

    @Operation(summary = "받을어음 확정 목록 조회", description = "검색 조건에 맞는 받을어음 확정 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<NoteReceivableConfirmResponse>>> selectNoteConfirmList(
            @Valid @RequestBody NoteReceivableConfirmSearchRequest request) {
        List<NoteReceivableConfirmResponse> result = noteReceivableConfirmService.selectNoteConfirmList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "받을어음 확정 저장", description = "선택된 받을어음 건을 확정/취소 처리합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveNoteConfirm(
            @Valid @RequestBody NoteReceivableConfirmSaveRequest request) {
        noteReceivableConfirmService.saveNoteConfirm(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
