/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PageResponse.java
 * 설명        : 페이징 처리된 데이터를 반환할 때 사용되는 공통 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.page;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "페이징 응답 DTO")
public class PageResponse<T> implements Serializable {

  private static final long serialVersionUID = -8535064671129315346L;

  @Schema(description = "페이징 처리된 데이터 목록")
  private List<T> list; // <<-- content -> list (PageInfo 호환)

  @Schema(description = "현재 페이지 번호 (1부터 시작)", example = "1")
  private int pageNum; // <<-- page -> pageNum (PageInfo 호환)

  @Schema(description = "페이지당 항목 수", example = "10")
  private int pageSize; // <<-- size -> pageSize (PageInfo 호환)

  @Schema(description = "총 항목 수", example = "100")
  private long total; // <<-- totalElements -> total (PageInfo 호환)

  @Schema(description = "총 페이지 수", example = "10")
  private int pages; // <<-- totalPages -> pages (PageInfo 호환)

  @Schema(description = "첫 페이지인지 여부", example = "true")
  private boolean isFirstPage; // <<-- first -> isFirstPage (PageInfo 호환)

  @Schema(description = "마지막 페이지인지 여부", example = "false")
  private boolean isLastPage; // <<-- last -> isLastPage (PageInfo 호환)

  @Schema(description = "이전 페이지 존재 여부", example = "false")
  private boolean hasPreviousPage; // (PageInfo 호환)

  @Schema(description = "다음 페이지 존재 여부", example = "true")
  private boolean hasNextPage; // (PageInfo 호환)

  // PageHelper의 PageInfo 객체를 받아서 PageResponse를 생성하는 생성자 (API 응답 일관성을 위해)
  public PageResponse(com.github.pagehelper.PageInfo<T> pageInfo) {
    this.list = pageInfo.getList();
    this.pageNum = pageInfo.getPageNum();
    this.pageSize = pageInfo.getPageSize();
    this.total = pageInfo.getTotal();
    this.pages = pageInfo.getPages();
    this.isFirstPage = pageInfo.isIsFirstPage();
    this.isLastPage = pageInfo.isIsLastPage();
    this.hasPreviousPage = pageInfo.isHasPreviousPage();
    this.hasNextPage = pageInfo.isHasNextPage();
  }
}
