/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppCommentService.java (appr-service)
 * 설명        : 결재 문서 댓글 관리 서비스
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 * - 2026.02.10 : Refactoring (Clean Code, Javadoc)
 */
package com.ocic.onerp.appr.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.appr.dto.AppCommentDto;
import com.ocic.onerp.appr.mapper.AppCommentMapper;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 결재 문서에 대한 댓글(의견) 기능을 관리하는 서비스 클래스입니다.
 * 댓글의 등록, 조회, 수정, 삭제 기능을 제공합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AppCommentService {

    private final AppCommentMapper appCommentMapper;

    /**
     * 특정 문서에 등록된 댓글 목록을 조회합니다.
     * 
     * @param docId 문서 ID
     * @return 댓글 목록 (작성일시 순 정렬)
     */
    @Transactional(readOnly = true)
    public List<AppCommentDto> selectAppCommentList(Long docId) {
        return appCommentMapper.selectAppCommentList(docId);
    }

    /**
     * 댓글을 저장합니다 (신규 등록 또는 수정).
     * 
     * @param comment 댓글 DTO
     * @return 저장된 댓글 ID
     * @throws OnerpBizException 필수 입력값 누락 시 발생
     */
    @Transactional
    public Long saveAppComment(AppCommentDto comment) {
        if (comment == null) throw new OnerpBizException(ErrorCode.INVALID_INPUT);

        // ID 존재 여부에 따라 신규/수정 분기
        boolean isNew = Optional.ofNullable(comment.getCommentId())
                .map(id -> id == 0)
                .orElse(true);

        if (isNew) {
            appCommentMapper.insertAppComment(comment);
        } else {
            // TODO: 실제 운영 환경에서는 작성자 본인 확인 절차가 필요합니다.
            appCommentMapper.updateAppComment(comment);
        }
        return comment.getCommentId();
    }

    /**
     * 댓글을 삭제합니다.
     * 
     * @param commentId 댓글 ID
     * @param userGuid 요청자 GUID (삭제 권한 확인용)
     */
    @Transactional
    public void deleteAppComment(Long commentId, String userGuid) {
        // TODO: 작성자 본인 확인 또는 관리자 권한 체크 로직 추가 권장
        appCommentMapper.deleteAppComment(commentId);
    }
}
