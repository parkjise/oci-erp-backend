/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BookmarkMapper.java (system-service)
 * 설명        : 즐겨찾기(MyBatis) Mapper
 * 변경이력    :
 * - 2026.01.20 : 김민수 (최초작성)
 */
package com.ocic.onerp.system.pgm.access.bookmark.mapper;

import com.ocic.onerp.system.pgm.access.bookmark.dto.BookmarkDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BookmarkMapper {
  List<BookmarkDto> selectBookmarks(
      @Param("officeId") String officeId,
      @Param("userId") String userId,
      @Param("groupId") String groupId
  );

  int insertBookmark(BookmarkDto bookmark);

  int deleteBookmark(
      @Param("officeId") String officeId,
      @Param("userId") String userId,
      @Param("groupId") String groupId,
      @Param("pgmNo") String pgmNo
  );
}

