/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FileController.java (system-service)
 * 설명        : 파일 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.file.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.system.common.file.dto.EatKeyRequest;
import com.ocic.onerp.system.common.file.dto.FileDto;
import com.ocic.onerp.system.common.file.dto.FileItem;
import com.ocic.onerp.system.common.file.dto.FileSaveRequest;
import com.ocic.onerp.system.common.file.dto.FileSearchRequest;
import com.ocic.onerp.system.common.file.dto.FileUploadRequest;
import jakarta.validation.Valid;
import com.ocic.onerp.system.common.file.service.FileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "파일 관리 API", description = "파일 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/files")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class FileController {

  private final FileService fileService;
  private final SecurityContextUtils securityContextUtils;

  @Value("${file.upload.directory:C:\\uploads}")
  private String uploadBaseDir;

  /**
   * 파일 목록 조회
   */
  @Operation(summary = "파일 목록 조회", description = "EAT_KEY로 파일 목록을 조회합니다.")
  @GetMapping("/list/{eatKey}")
  public ResponseEntity<ApiResponse<List<FileItem>>> getFileList(
      @Parameter(in = ParameterIn.PATH, name = "eatKey", description = "EAT_KEY", example = "1", required = true)
      @PathVariable("eatKey") Long eatKey,
      @Parameter(in = ParameterIn.QUERY, name = "eatIdx", description = "EAT_IDX", example = "1", required = false)
      @RequestParam(value = "eatIdx", required = false) String eatIdx) {
    List<FileItem> fileList = fileService.getFileList(eatKey, eatIdx);
    return ResponseEntity.ok(ApiResponse.success(fileList));
  }

  /**
   * 파일 업로드 (단일 또는 여러 파일)
   */
  @Operation(summary = "파일 업로드", description = "단일 또는 여러 파일을 업로드합니다.")
  @PostMapping("/upload")
  public ResponseEntity<ApiResponse<List<FileItem>>> uploadFile(
      @Parameter(description = "업로드할 파일들", required = true)
      @RequestParam("files") MultipartFile[] files,
      @Parameter(description = "EAT_KEY", required = true)
      @RequestParam("eatKey") Long eatKey,
      @Parameter(description = "EDMS 코드", required = false)
      @RequestParam(value = "edmsCode", required = false) String edmsCode,
      @Parameter(description = "부서코드", required = false)
      @RequestParam(value = "deptcode", required = false) String deptcode,
      @Parameter(description = "서브 디렉토리", required = false)
      @RequestParam(value = "subDir", required = false) String subDir) throws IOException {
    
    if (files == null || files.length == 0) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    FileUploadRequest request = new FileUploadRequest();
    request.setEatKey(eatKey);
    request.setEdmsCode(edmsCode);
    request.setDeptcode(deptcode);
    request.setSubDir(subDir);
    
    List<FileItem> fileItems = fileService.uploadFiles(files, request);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(fileItems));
  }

  /**
   * 파일 정보 저장
   */
  @Operation(summary = "파일 정보 저장", description = "파일 정보를 등록/수정/삭제합니다.")
  @PostMapping("/save/{eatKey}")
  public ResponseEntity<ApiResponse<List<FileItem>>> saveFileList(
      @Parameter(in = ParameterIn.PATH, name = "eatKey", description = "EAT_KEY", example = "1", required = true)
      @PathVariable("eatKey") Long eatKey,
      @Valid @RequestBody FileSaveRequest request) {
    List<FileItem> fileList = fileService.saveFileList(request.getFileList(), eatKey);
    return ResponseEntity.ok(ApiResponse.success(fileList));
  }

  /**
   * 파일 다운로드
   */
  @Operation(summary = "파일 다운로드", description = "파일을 다운로드합니다.")
  @GetMapping("/download/{eatKey}/{eatIdx}")
  public ResponseEntity<Resource> downloadFile(
      @Parameter(in = ParameterIn.PATH, name = "eatKey", description = "EAT_KEY", example = "1", required = true)
      @PathVariable("eatKey") Long eatKey,
      @Parameter(in = ParameterIn.PATH, name = "eatIdx", description = "EAT_IDX", example = "1", required = true)
      @PathVariable("eatIdx") String eatIdx) throws IOException {
    
    FileDto fileDto = fileService.getFileForDownload(eatKey, eatIdx);
    
    String filePath = getFilePath(fileDto);
    File file = new File(filePath);
    
    if (!file.exists()) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }
    
    // FileSystemResource 사용 - 스트림을 자동으로 관리함
    Resource resource = new FileSystemResource(file);
    
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
    String encodedFileName = new String(fileDto.getFileName().getBytes("UTF-8"), "ISO-8859-1");
    headers.setContentDispositionFormData("attachment", encodedFileName);
    headers.setContentLength(file.length());
    
    return ResponseEntity.ok()
        .headers(headers)
        .body(resource);
  }

  /**
   * 파일 미리보기
   */
  @Operation(summary = "파일 미리보기", description = "파일을 미리보기합니다.")
  @GetMapping("/preview/{eatKey}/{eatIdx}")
  public ResponseEntity<Resource> previewFile(
      @Parameter(in = ParameterIn.PATH, name = "eatKey", description = "EAT_KEY", example = "1", required = true)
      @PathVariable("eatKey") Long eatKey,
      @Parameter(in = ParameterIn.PATH, name = "eatIdx", description = "EAT_IDX", example = "1", required = true)
      @PathVariable("eatIdx") String eatIdx) throws IOException {
    
    FileDto fileDto = fileService.getFileForDownload(eatKey, eatIdx);
    
    String filePath = getFilePath(fileDto);
    File file = new File(filePath);
    
    if (!file.exists()) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }
    
    // FileSystemResource 사용 - 스트림을 자동으로 관리함
    Resource resource = new FileSystemResource(file);
    
    MediaType mediaType = getMediaType(fileDto.getFileName());
    
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(mediaType);
    headers.setContentLength(file.length());
    
    return ResponseEntity.ok()
        .headers(headers)
        .body(resource);
  }

  /**
   * 파일 삭제
   */
  @Operation(summary = "파일 삭제", description = "파일을 삭제합니다.")
  @DeleteMapping("/{eatKey}/{eatIdx}")
  public ResponseEntity<ApiResponse<Void>> deleteFile(
      @Parameter(in = ParameterIn.PATH, name = "eatKey", description = "EAT_KEY", example = "1", required = true)
      @PathVariable("eatKey") Long eatKey,
      @Parameter(in = ParameterIn.PATH, name = "eatIdx", description = "EAT_IDX", example = "1", required = true)
      @PathVariable("eatIdx") String eatIdx) {
    fileService.deleteFile(eatKey, eatIdx);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 전체 파일 다운로드 (ZIP 압축)
   */
  @Operation(
      summary = "전체 파일 다운로드 (ZIP)", 
      description = "EAT_KEY에 해당하는 모든 파일을 ZIP으로 압축하여 다운로드합니다. " +
                    "다운로드되는 ZIP 파일명은 첫 번째 파일명 기준으로 '파일명 외 N건.zip' 형식으로 자동 생성됩니다. " +
                    "예: 첫 번째 파일이 'document.pdf'이고 총 5개 파일이 있으면 'document 외 4건.zip'으로 다운로드됩니다."
  )
  @GetMapping("/downloadAll/{eatKey}")
  public ResponseEntity<Resource> downloadAllFiles(
      @Parameter(in = ParameterIn.PATH, name = "eatKey", description = "EAT_KEY", example = "1", required = true)
      @PathVariable("eatKey") Long eatKey) throws IOException {
    
    // 파일 목록 조회 (파일명 생성용)
    List<FileItem> fileList = fileService.getFileList(eatKey, null);
    
    File zipFile = fileService.getFilesAsZip(eatKey);
    
    try {
      Resource resource = new FileSystemResource(zipFile);
      
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
      
      // ZIP 파일명 생성: 첫 번째 파일명 외 N건.zip
      String zipFileName;
      if (fileList != null && !fileList.isEmpty()) {
        String firstName = fileList.get(0).getName();
        if (firstName != null && !firstName.isEmpty()) {
          // 확장자 제거
          int lastDotIndex = firstName.lastIndexOf(".");
          String nameWithoutExt = lastDotIndex > 0 
              ? firstName.substring(0, lastDotIndex) 
              : firstName;
          
          int totalCount = fileList.size();
          if (totalCount > 1) {
            zipFileName = nameWithoutExt + " 외 " + (totalCount - 1) + "건.zip";
          } else {
            // 파일이 1개인 경우
            zipFileName = firstName;
            if (!zipFileName.endsWith(".zip")) {
              zipFileName += ".zip";
            }
          }
        } else {
          zipFileName = "files_" + eatKey + ".zip";
        }
      } else {
        zipFileName = "files_" + eatKey + ".zip";
      }
      
      String encodedFileName = new String(zipFileName.getBytes("UTF-8"), "ISO-8859-1");
      headers.setContentDispositionFormData("attachment", encodedFileName);
      headers.setContentLength(zipFile.length());
      
      // 임시 파일은 응답 후 삭제
      zipFile.deleteOnExit();
      
      return ResponseEntity.ok()
          .headers(headers)
          .body(resource);
    } catch (Exception e) {
      // 오류 발생 시 임시 파일 정리
      if (zipFile.exists()) {
        zipFile.delete();
      }
      throw e;
    }
  }

  /**
   * EAT_KEY 생성
   */
  @Operation(summary = "EAT_KEY 생성", description = "EAT_KEY를 생성하고 인덱스를 등록합니다.")
  @PostMapping("/createEatKey")
  public ResponseEntity<ApiResponse<Long>> createEatKey(
      @Valid @RequestBody EatKeyRequest request) {
    String createUser = securityContextUtils.getCurrentEmpCode()
        .orElseThrow(() -> new OnerpBizException(ErrorCode.UNAUTHORIZED));
    
    Long eatKey = fileService.createEatKey(request.getEatPath(), createUser);
    return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(eatKey));
  }

  /**
   * EAT_KEY 조회
   */
  @Operation(summary = "EAT_KEY 조회", description = "EAT_KEY를 조회합니다 (생성하지 않음).")
  @GetMapping("/getEatKey")
  public ResponseEntity<ApiResponse<Long>> getEatKey() {
    Long eatKey = fileService.getEatKey();
    return ResponseEntity.ok(ApiResponse.success(eatKey));
  }

  /**
   * 파일 목록 조회 (selectEdmsFile)
   */
  @Operation(summary = "파일 목록 조회", description = "파일 목록을 조회합니다.")
  @PostMapping("/selectEdmsFile")
  public ResponseEntity<ApiResponse<List<FileItem>>> selectEdmsFile(
      @Valid @RequestBody FileSearchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    Long eatKey = request.getEffectiveEatKey();
    String eatIdx = request.getEffectiveEatIdx();
    
    if (eatKey == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    List<FileItem> fileList = fileService.getFileList(eatKey, eatIdx);
    return ResponseEntity.ok(ApiResponse.success(fileList));
  }

  private String getFilePath(FileDto fileDto) {
    // REMOTE_PATH는 DB에 "/"로 저장되므로 File.separator로 변환
    String normalizedPath = fileDto.getRemotePath().replace("/", File.separator);
    return uploadBaseDir + File.separator + normalizedPath + File.separator + fileDto.getRemoteFile();
  }

  private MediaType getMediaType(String fileName) {
    if (fileName == null) {
      return MediaType.APPLICATION_OCTET_STREAM;
    }
    String lower = fileName.toLowerCase();
    if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
      return MediaType.IMAGE_JPEG;
    }
    if (lower.endsWith(".png")) {
      return MediaType.IMAGE_PNG;
    }
    if (lower.endsWith(".gif")) {
      return MediaType.IMAGE_GIF;
    }
    if (lower.endsWith(".pdf")) {
      return MediaType.APPLICATION_PDF;
    }
    return MediaType.APPLICATION_OCTET_STREAM;
  }
}

