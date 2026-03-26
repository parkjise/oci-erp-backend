package com.ocic.onerp.tr.notes.notesreceivable.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireDetailRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireHistoryResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireListResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireMasterResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.NoteReceivableSlipInqireSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.service.NoteReceivableSlipInqireService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "받을어음 상세조회 API", description = "받을어음 상세조회 목록/상세 API")
@Slf4j
@RestController
@RequestMapping("/fcm/tr/notes/notesreceivable/note-slip-inqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class NoteReceivableSlipInqireController {

    private final NoteReceivableSlipInqireService noteReceivableSlipInqireService;

    @PostMapping("/list")
    @Operation(summary = "받을어음 상세조회 목록 조회", description = "검색 조건에 맞는 받을어음 목록을 조회합니다.")
    public ResponseEntity<ApiResponse<List<NoteReceivableSlipInqireListResponse>>> selectNoteSlipInqireList(
            @RequestBody @Valid NoteReceivableSlipInqireSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(noteReceivableSlipInqireService.selectNoteSlipInqireList(request)));
    }

    @PostMapping("/master")
    @Operation(summary = "받을어음 상세조회 마스터 조회", description = "선택한 받을어음의 마스터 정보를 조회합니다.")
    public ResponseEntity<ApiResponse<List<NoteReceivableSlipInqireMasterResponse>>> selectNoteSlipInqireMaster(
            @RequestBody @Valid NoteReceivableSlipInqireDetailRequest request) {
        return ResponseEntity.ok(ApiResponse.success(noteReceivableSlipInqireService.selectNoteSlipInqireMaster(request)));
    }

    @PostMapping("/history")
    @Operation(summary = "받을어음 상세조회 이력 조회", description = "선택한 받을어음의 이력 정보를 조회합니다.")
    public ResponseEntity<ApiResponse<List<NoteReceivableSlipInqireHistoryResponse>>> selectNoteSlipInqireHistory(
            @RequestBody @Valid NoteReceivableSlipInqireDetailRequest request) {
        return ResponseEntity.ok(ApiResponse.success(noteReceivableSlipInqireService.selectNoteSlipInqireHistory(request)));
    }
}
