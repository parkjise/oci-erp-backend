/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BookmarkService.java (system-service)
 * 설명        : 즐겨찾기 저장/조회 서비스
 * 변경이력    :
 * - 2026.01.20 : 김민수 (최초작성)
 */
package com.ocic.onerp.system.pgm.access.bookmark.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.system.pgm.access.bookmark.dto.BookmarkDto;
import com.ocic.onerp.system.pgm.access.bookmark.dto.BookmarkSaveRequest;
import com.ocic.onerp.system.pgm.access.bookmark.mapper.BookmarkMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookmarkService {
  private static final String DEFAULT_GROUP_ID = "G9000";
  private static final String DEFAULT_GROUP_NAME = "즐겨찾기";

  private final BookmarkMapper bookmarkMapper;
  private final SecurityContextUtils securityContextUtils;

  @Transactional(readOnly = true)
  public List<BookmarkDto> selectMyBookmarks() {
    final String officeId = OnerpConstants.DEFAULT_OFFICE_ID;
    final String userId = securityContextUtils.getCurrentUserIdOrSystem();
    return bookmarkMapper.selectBookmarks(officeId, userId, DEFAULT_GROUP_ID);
  }

  @Transactional
  public void saveMyBookmark(BookmarkSaveRequest request) {
    final String officeId = OnerpConstants.DEFAULT_OFFICE_ID;
    final String userId = securityContextUtils.getCurrentUserIdOrSystem();
    final String createdBy = securityContextUtils.getCurrentUserIdOrSystem();
    final int orderSeq = request.getOrderSeq() == null ? 0 : request.getOrderSeq();

    BookmarkDto bookmark = BookmarkDto.builder()
        .officeId(officeId)
        .userId(userId)
        .pgmNo(request.getPgmNo())
        .orderSeq(orderSeq)
        .groupId(DEFAULT_GROUP_ID)
        .groupName(DEFAULT_GROUP_NAME)
        .createdBy(createdBy)
        .build();

    // update 없이 delete 후 insert로 처리
    bookmarkMapper.deleteBookmark(officeId, userId, DEFAULT_GROUP_ID, request.getPgmNo());
    bookmarkMapper.insertBookmark(bookmark);
  }

  @Transactional
  public void deleteMyBookmark(String pgmNo) {
    final String officeId = OnerpConstants.DEFAULT_OFFICE_ID;
    final String userId = securityContextUtils.getCurrentUserIdOrSystem();
    bookmarkMapper.deleteBookmark(officeId, userId, DEFAULT_GROUP_ID, pgmNo);
  }
}

