/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FileService.java (system-service)
 * 설명        : 파일 관리 서비스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.file.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.system.common.file.dto.EatKeyRequest;
import com.ocic.onerp.system.common.file.dto.EatKeyResponse;
import com.ocic.onerp.system.common.file.dto.FileDto;
import com.ocic.onerp.system.common.file.dto.FileItem;
import com.ocic.onerp.system.common.file.dto.FileSearchRequest;
import com.ocic.onerp.system.common.file.dto.FileUploadRequest;
import com.ocic.onerp.system.common.file.mapper.FileMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileService {

  private final FileMapper fileMapper;

  @Value("${file.upload.directory:C:\\uploads}")
  private String uploadBaseDir;

  @Value("${gateway.url:http://localhost:8081}")
  private String gatewayUrl;

  /**
   * 파일 목록 조회
   */
  @Transactional(readOnly = true)
  public List<FileItem> getFileList(Long eatKey, String eatIdx) {
    if (eatKey == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    FileSearchRequest searchRequest = new FileSearchRequest();
    searchRequest.setAsKey(eatKey);
    searchRequest.setAsIdx(eatIdx);

    List<FileDto> fileList = fileMapper.selectFile(searchRequest);
    return convertToFileItemList(fileList);
  }

  /**
   * 파일 업로드
   */
  @Transactional
  public FileItem uploadFile(MultipartFile file, FileUploadRequest request) throws IOException {
    if (file == null || file.isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    if (request == null || request.getEatKey() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // AS-IS 방식: REMOTE_PATH는 "yyyy/MM/dd/000000000{EAT_KEY}" 형식
    // 예: "2025/10/28/000000000553805"
    String datePath = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
    String eatKeyStr = String.format("%015d", request.getEatKey()); // 15자리로 패딩 (AS-IS 형식)
    String remotePath = datePath + File.separator + eatKeyStr;

    // EAT_IDX 생성 (ASIS 방식: "FZZZZ" + 5자리 숫자 = 총 10자리)
    // ASIS 참고: 같은 EAT_KEY 내에서 순차적으로 증가하는 번호 사용
    // 형식: "FZZZZ" + 5자리 숫자 (예: "FZZZZ00001", "FZZZZ00002")
    // 같은 EAT_KEY 내에서 최대 EAT_IDX를 조회하여 +1
    String maxEatIdx = fileMapper.selectMaxEatIdx(request.getEatKey());
    int nextSeq = 1;
    
    if (maxEatIdx != null && maxEatIdx.startsWith("FZZZZ")) {
      try {
        // "FZZZZ" 제거하고 숫자 부분 추출
        String numPart = maxEatIdx.substring(5);
        int maxSeq = Integer.parseInt(numPart);
        nextSeq = maxSeq + 1;
      } catch (NumberFormatException e) {
        log.warn("EAT_IDX 파싱 실패: {}, 기본값 1 사용", maxEatIdx);
        nextSeq = 1;
      }
    }
    
    // 5자리 숫자로 포맷팅 (최대 99999)
    if (nextSeq > 99999) {
      throw new OnerpBizException("MSG_SY_0119");
    }
    
    String eatIdx = "FZZZZ" + String.format("%05d", nextSeq);

    // 저장 파일명 생성 (ASIS 방식: eatIdx + 확장자)
    // REMOTE_FILE 컬럼은 VARCHAR2(20)이므로 eatIdx(10자리) + 확장자 형식 사용
    String originalFilename = file.getOriginalFilename();
    String extension = "";
    if (originalFilename != null && originalFilename.contains(".")) {
      extension = originalFilename.substring(originalFilename.lastIndexOf("."));
    }
    String storedFileName = eatIdx + extension;

    // 파일 저장 (물리적 경로)
    String uploadPath = uploadBaseDir + File.separator + remotePath;
    createDirectory(uploadPath);
    Path filePath = Paths.get(uploadPath, storedFileName);
    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    // DB 저장 (감사 필드는 인터셉터에서 자동 설정)
    request.setEatIdx(eatIdx);
    request.setFileName(originalFilename);
    request.setRemoteFile(storedFileName);
    request.setRemotePath(remotePath.replace(File.separator, "/")); // DB에는 슬래시로 저장
    request.setFileSize(file.getSize());
    request.setChangeWebimg("N");
    request.setIoFlag("I");
    
    // EDMS_CODE 기본값 설정 (AS-IS: "00000")
    if (request.getEdmsCode() == null || request.getEdmsCode().isEmpty()) {
      request.setEdmsCode("00000");
    }

    fileMapper.insertFile(request);

    // FileItem 생성
    return FileItem.builder()
        .uid(eatIdx)
        .name(originalFilename)
        .status("done")
        .url(gatewayUrl + "/system/files/download/" + request.getEatKey() + "/" + eatIdx)
        .thumbUrl(isImage(originalFilename) ? gatewayUrl + "/system/files/preview/" + request.getEatKey() + "/" + eatIdx : null)
        .size(file.getSize())
        .type(file.getContentType())
        .fileSeq(request.getEatKey())
        .dataSeq(request.getEatKey())
        .storedFileNm(storedFileName)
        .fileUploadDate(LocalDateTime.now())
        .build();
  }

  /**
   * 여러 파일 업로드 (배치)
   */
  @Transactional
  public List<FileItem> uploadFiles(MultipartFile[] files, FileUploadRequest request) throws IOException {
    if (files == null || files.length == 0) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    if (request == null || request.getEatKey() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    List<FileItem> fileItems = new ArrayList<>();
    
    // 각 파일을 순차적으로 업로드
    for (MultipartFile file : files) {
      if (file != null && !file.isEmpty()) {
        FileItem fileItem = uploadFile(file, request);
        fileItems.add(fileItem);
      }
    }
    
    return fileItems;
  }

  /**
   * 파일 정보 저장 (등록/수정/삭제)
   */
  @Transactional
  public List<FileItem> saveFileList(List<FileItem> fileList, Long eatKey) {
    if (fileList == null || fileList.isEmpty()) {
      return new ArrayList<>();
    }

    for (FileItem fileItem : fileList) {
      String rowStatus = fileItem.getStatus();
      if ("C".equals(rowStatus) || "done".equals(rowStatus)) {
        // 등록은 이미 uploadFile에서 처리되므로 여기서는 수정만 처리
        // 필요시 수정 로직 추가
      } else if ("D".equals(rowStatus) || "removed".equals(rowStatus)) {
        deleteFile(eatKey, fileItem.getUid());
      }
    }

    // 저장 후 재조회
    return getFileList(eatKey, null);
  }

  /**
   * 파일 다운로드용 파일 정보 조회
   */
  @Transactional(readOnly = true)
  public FileDto getFileForDownload(Long eatKey, String eatIdx) {
    if (eatKey == null || eatIdx == null || eatIdx.isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    FileSearchRequest searchRequest = new FileSearchRequest();
    searchRequest.setAsKey(eatKey);
    searchRequest.setAsIdx(eatIdx);

    List<FileDto> fileList = fileMapper.selectFile(searchRequest);
    if (fileList == null || fileList.isEmpty()) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }

    return fileList.get(0);
  }

  /**
   * 파일 삭제
   */
  @Transactional
  public void deleteFile(Long eatKey, String eatIdx) {
    if (eatKey == null || eatIdx == null || eatIdx.isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    FileSearchRequest searchRequest = new FileSearchRequest();
    searchRequest.setAsKey(eatKey);
    searchRequest.setAsIdx(eatIdx);

    // 파일 정보 조회
    List<FileDto> fileList = fileMapper.selectFile(searchRequest);
    if (fileList != null && !fileList.isEmpty()) {
      FileDto fileInfo = fileList.get(0);
      String remotePath = fileInfo.getRemotePath();
      String remoteFile = fileInfo.getRemoteFile();

      // 물리적 파일 삭제
      // REMOTE_PATH는 DB에 "/"로 저장되므로 File.separator로 변환
      if (remotePath != null && remoteFile != null) {
        String normalizedPath = remotePath.replace("/", File.separator);
        String filePath = uploadBaseDir + File.separator + normalizedPath + File.separator + remoteFile;
        deletePhysicalFile(filePath);
      }
    }

    // DB 삭제
    FileSearchRequest deleteRequest = new FileSearchRequest();
    deleteRequest.setAsKey(eatKey);
    deleteRequest.setAsIdx(eatIdx);
    fileMapper.deleteFile(deleteRequest);
  }

  /**
   * EAT_KEY 생성
   */
  @Transactional
  public Long createEatKey(String eatPath, String createUser) {
    EatKeyResponse keyResponse = fileMapper.selectEatKeySeq();
    Long eatKey = keyResponse.getEatKey();

    EatKeyRequest indexRequest = new EatKeyRequest();
    indexRequest.setEatKey(eatKey);
    indexRequest.setEatPath(eatPath);
    // createUser는 인터셉터에서 자동 설정 (파라미터로 전달된 경우는 그대로 사용)
    if (createUser == null) {
      // null이면 인터셉터가 자동으로 설정
    } else {
      indexRequest.setCreateUser(createUser);
    }

    fileMapper.insertIndex(indexRequest);
    return eatKey;
  }

  /**
   * EAT_KEY 조회 (생성하지 않고 조회만)
   */
  @Transactional(readOnly = true)
  public Long getEatKey() {
    EatKeyResponse keyResponse = fileMapper.selectEatKeySeq();
    return keyResponse.getEatKey();
  }

  /**
   * 여러 파일을 ZIP으로 압축
   */
  @Transactional(readOnly = true)
  public File getFilesAsZip(Long eatKey) throws IOException {
    if (eatKey == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 파일 목록 조회
    FileSearchRequest searchRequest = new FileSearchRequest();
    searchRequest.setAsKey(eatKey);
    List<FileDto> fileList = fileMapper.selectFile(searchRequest);

    if (fileList == null || fileList.isEmpty()) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }

    // 임시 ZIP 파일 생성
    File zipFile = File.createTempFile("files_", ".zip");
    
    try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFile))) {
      for (FileDto fileDto : fileList) {
        String normalizedPath = fileDto.getRemotePath().replace("/", File.separator);
        String filePath = uploadBaseDir + File.separator + normalizedPath + File.separator + fileDto.getRemoteFile();
        File file = new File(filePath);

        if (file.exists() && file.isFile()) {
          // ZIP 엔트리 추가 (파일명은 원본 파일명 사용)
          ZipEntry zipEntry = new ZipEntry(fileDto.getFileName());
          zos.putNextEntry(zipEntry);

          // 파일 내용 복사
          try (FileInputStream fis = new FileInputStream(file)) {
            byte[] buffer = new byte[8192];
            int length;
            while ((length = fis.read(buffer)) > 0) {
              zos.write(buffer, 0, length);
            }
          }
          zos.closeEntry();
        }
      }
    }

    return zipFile;
  }

  private List<FileItem> convertToFileItemList(List<FileDto> fileList) {
    return fileList.stream()
        .map(this::convertToFileItem)
        .toList();
  }

  private FileItem convertToFileItem(FileDto fileDto) {
    return FileItem.builder()
        .uid(fileDto.getEatIdx())
        .name(fileDto.getFileName())
        .status("done")
        .url(gatewayUrl + "/system/files/download/" + fileDto.getEatKey() + "/" + fileDto.getEatIdx())
        .thumbUrl(isImage(fileDto.getFileName()) ? gatewayUrl + "/system/files/preview/" + fileDto.getEatKey() + "/" + fileDto.getEatIdx() : null)
        .size(fileDto.getFileSize())
        .type(getContentType(fileDto.getFileName()))
        .fileSeq(fileDto.getEatKey())
        .dataSeq(fileDto.getEatKey())
        .storedFileNm(fileDto.getRemoteFile())
        .fileUploadDate(fileDto.getCreateDate())
        .build();
  }

  private boolean isImage(String fileName) {
    if (fileName == null) {
      return false;
    }
    String lower = fileName.toLowerCase();
    return lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png")
        || lower.endsWith(".gif") || lower.endsWith(".bmp") || lower.endsWith(".webp");
  }

  private String getContentType(String fileName) {
    if (fileName == null) {
      return "application/octet-stream";
    }
    String lower = fileName.toLowerCase();
    if (lower.endsWith(".pdf")) {
      return "application/pdf";
    }
    if (lower.endsWith(".doc") || lower.endsWith(".docx")) {
      return "application/msword";
    }
    if (lower.endsWith(".xls") || lower.endsWith(".xlsx")) {
      return "application/vnd.ms-excel";
    }
    if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
      return "image/jpeg";
    }
    if (lower.endsWith(".png")) {
      return "image/png";
    }
    if (lower.endsWith(".gif")) {
      return "image/gif";
    }
    return "application/octet-stream";
  }

  private void createDirectory(String path) {
    try {
      Path directoryPath = Paths.get(path);
      if (!Files.exists(directoryPath)) {
        Files.createDirectories(directoryPath);
        log.info("디렉토리 생성 성공: {}", path);
      }
    } catch (IOException e) {
      log.error("디렉토리 생성 실패: {}", path, e);
      throw new OnerpBizException("MSG_SY_0120", path);
    }
  }

  private void deletePhysicalFile(String filePath) {
    if (filePath == null || filePath.isEmpty()) {
      return;
    }
    File file = new File(filePath);
    if (file.exists()) {
      try {
        if (file.delete()) {
          log.info("파일이 성공적으로 삭제되었습니다: {}", filePath);
        } else {
          log.warn("파일 삭제에 실패했습니다: {}", filePath);
        }
      } catch (SecurityException e) {
        log.error("파일 삭제에 대한 권한이 없습니다: {}", filePath, e);
      } catch (Exception e) {
        log.error("파일 삭제 중 오류가 발생했습니다: {}", filePath, e);
      }
    } else {
      log.warn("파일이 존재하지 않습니다: {}", filePath);
    }
  }

}

