/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppCommentMapper.java (appr-service)
 * 설명        : 결재 문서 댓글 관리 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.appr.dto.AppCommentDto;

@Mapper
public interface AppCommentMapper {
    List<AppCommentDto> selectAppCommentList(Long docId);

    AppCommentDto selectAppCommentDetail(Long commentId);

    int insertAppComment(AppCommentDto param);

    int updateAppComment(AppCommentDto param);

    int deleteAppComment(Long commentId);
}
