package com.ocic.onerp.hr.management.basic.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.hr.management.basic.dto.request.HrMastrSrchRequest;
import com.ocic.onerp.hr.management.basic.dto.response.HrMastrResponse;
import com.ocic.onerp.hr.management.basic.service.HrMastrService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : HrMastrController.java
 * 설명        : 인사마스터 API 컨트롤러
 * 변경이력    :
 * - 2026.03.05 : LeeSangChan (최초 작성)
 */
@Tag(name = "인사마스터 API", description = "인사마스터 정보 조회 및 관리를 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/hr/management/basic/hr-mastr")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class HrMastrController {

    private final HrMastrService hrMastrService;

    /**
     * 인사마스터 목록 조회
     */
    @Operation(summary = "인사마스터 목록 조회", description = "검색조건에 맞는 인사마스터 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<HrMastrResponse>>> selectHrMastrList(
            @RequestBody HrMastrSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrList(request)));
    }

    /**
     * 인사마스터(인사) 조회
     */
    @Operation(summary = "인사마스터(인사) 조회", description = "인사 기본 정보를 조회합니다.")
    @GetMapping("/{empyId}/basic")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrBasicList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrBasicList(request)));
    }

    /**
     * 인사마스터(발령) 조회
     */
    @Operation(summary = "인사마스터(발령) 조회", description = "인사 발령 정보를 조회합니다.")
    @GetMapping("/{empyId}/order")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrOrderList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrOrderList(request)));
    }

    /**
     * 인사마스터(학력) 조회
     */
    @Operation(summary = "인사마스터(학력) 조회", description = "인사 학력 정보를 조회합니다.")
    @GetMapping("/{empyId}/acdcr")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrAcdcrList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrAcdcrList(request)));
    }

    /**
     * 인사마스터(가족) 조회
     */
    @Operation(summary = "인사마스터(가족) 조회", description = "인사 가족 정보를 조회합니다.")
    @GetMapping("/{empyId}/fmlly")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrFmllyList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrFmllyList(request)));
    }

    /**
     * 인사마스터(경력) 조회
     */
    @Operation(summary = "인사마스터(경력) 조회", description = "인사 경력 정보를 조회합니다.")
    @GetMapping("/{empyId}/creer")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrCreerList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrCreerList(request)));
    }

    /**
     * 인사마스터(자격) 조회
     */
    @Operation(summary = "인사마스터(자격) 조회", description = "인사 자격 정보를 조회합니다.")
    @GetMapping("/{empyId}/qllcs")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrQllcsList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrQllcsList(request)));
    }

    /**
     * 인사마스터(자격 선임) 조회
     */
    @Operation(summary = "인사마스터(자격 선임) 조회", description = "자격 선임 상세 정보를 조회합니다.")
    @GetMapping("/{empyId}/qllcs/{paqllcsId}/dtl")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrQllcsDtlList(
            @PathVariable("empyId") String empyId,
            @PathVariable("paqllcsId") String paqllcsId, @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        request.setAsPaqllcsId(paqllcsId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrQllcsDtlList(request)));
    }

    /**
     * 인사마스터(상벌) 조회
     */
    @Operation(summary = "인사마스터(상벌) 조회", description = "인사 상벌 정보를 조회합니다.")
    @GetMapping("/{empyId}/prize")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrPrizeList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrPrizeList(request)));
    }

    /**
     * 인사마스터(교육) 조회
     */
    @Operation(summary = "인사마스터(교육) 조회", description = "인사 교육 정보를 조회합니다.")
    @GetMapping("/{empyId}/edude")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrEdudeList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrEdudeList(request)));
    }

    /**
     * 인사마스터(외국어) 조회
     */
    @Operation(summary = "인사마스터(외국어) 조회", description = "인사 외국어 정보를 조회합니다.")
    @GetMapping("/{empyId}/frgnl")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrFrgnlList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrFrgnlList(request)));
    }

    /**
     * 인사마스터(평가) 조회
     */
    @Operation(summary = "인사마스터(평가) 조회", description = "인사 평가 정보를 조회합니다.")
    @GetMapping("/{empyId}/person-eval")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrPersonEvalList(
            @PathVariable("empyId") String empyId, @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrPersonEvalList(request)));
    }

    /**
     * 인사마스터(파일) 조회
     */
    @Operation(summary = "인사마스터(파일) 조회", description = "인사 파일 정보를 조회합니다.")
    @GetMapping("/{empyId}/hr-file")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectHrMastrHrFileList(
            @PathVariable("empyId") String empyId,
            @ModelAttribute("request") HrMastrSrchRequest request) {
        request.setAsEmpyId(empyId);
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.selectHrMastrHrFileList(request)));
    }

    /**
     * 인사마스터 저장
     */
    @Operation(summary = "인사마스터 저장", description = "인사 기본 정보를 저장합니다.")
    @PostMapping("/basic/save")
    public ResponseEntity<ApiResponse<Void>> saveHrMastrBasic(@RequestBody List<Map<String, Object>> records) {
        hrMastrService.saveHrMastrBasic(records);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 인사마스터(학력) 저장
     */
    @Operation(summary = "인사마스터(학력) 저장", description = "학력 정보를 저장합니다.")
    @PostMapping("/acdcr/save")
    public ResponseEntity<ApiResponse<Void>> saveHrMastrAcdcr(@RequestBody List<Map<String, Object>> records) {
        hrMastrService.saveHrMastrAcdcr(records);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 인사마스터(가족) 저장
     */
    @Operation(summary = "인사마스터(가족) 저장", description = "가족 정보를 저장합니다.")
    @PostMapping("/fmlly/save")
    public ResponseEntity<ApiResponse<Void>> saveHrMastrFmlly(@RequestBody List<Map<String, Object>> records) {
        hrMastrService.saveHrMastrFmlly(records);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 인사마스터(경력) 저장
     */
    @Operation(summary = "인사마스터(경력) 저장", description = "경력 정보를 저장합니다.")
    @PostMapping("/creer/save")
    public ResponseEntity<ApiResponse<Void>> saveHrMastrCreer(@RequestBody List<Map<String, Object>> records) {
        hrMastrService.saveHrMastrCreer(records);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 인사마스터(자격) 저장
     */
    @Operation(summary = "인사마스터(자격) 저장", description = "자격 정보를 저장합니다.")
    @PostMapping("/qllcs/save")
    public ResponseEntity<ApiResponse<Map<String, Integer>>> saveHrMastrQllcs(
            @RequestBody Map<String, Object> request) {
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.saveHrMastrQllcs(request)));
    }

    /**
     * 인사마스터(상벌) 저장
     */
    @Operation(summary = "인사마스터(상벌) 저장", description = "상벌 정보를 저장합니다.")
    @PostMapping("/prize/save")
    public ResponseEntity<ApiResponse<Void>> saveHrMastrPrize(@RequestBody List<Map<String, Object>> records) {
        hrMastrService.saveHrMastrPrize(records);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 인사마스터(교육) 저장
     */
    @Operation(summary = "인사마스터(교육) 저장", description = "교육 정보를 저장합니다.")
    @PostMapping("/edude/save")
    public ResponseEntity<ApiResponse<Void>> saveHrMastrEdude(@RequestBody List<Map<String, Object>> records) {
        hrMastrService.saveHrMastrEdude(records);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 인사마스터(외국어) 저장
     */
    @Operation(summary = "인사마스터(외국어) 저장", description = "외국어 정보를 저장합니다.")
    @PostMapping("/frgnl/save")
    public ResponseEntity<ApiResponse<Void>> saveHrMastrFrgnl(@RequestBody List<Map<String, Object>> records) {
        hrMastrService.saveHrMastrFrgnl(records);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 인사마스터(파일) 저장
     */
    @Operation(summary = "인사마스터(파일) 저장", description = "파일 정보를 저장합니다.")
    @PostMapping("/hr-file/save")
    public ResponseEntity<ApiResponse<Void>> saveHrMastrHrFile(@RequestBody List<Map<String, Object>> records) {
        hrMastrService.saveHrMastrHrFile(records);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 생일 변환
     */
    @Operation(summary = "생일 변환", description = "양음력 생일을 변환합니다.")
    @GetMapping("/search-sunlun")
    public ResponseEntity<ApiResponse<Map<String, Object>>> searchSunlun(
            @ModelAttribute("request") Map<String, Object> request) {
        return ResponseEntity.ok(ApiResponse.success(hrMastrService.searchSunlun(request)));
    }
}
