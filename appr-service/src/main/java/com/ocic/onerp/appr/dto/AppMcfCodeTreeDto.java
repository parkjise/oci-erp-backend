package com.ocic.onerp.appr.dto;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "결재 양식 레이아웃 코드 트리 노드 DTO")
public class AppMcfCodeTreeDto {

    @Schema(description = "노드 고유키 (mcfCode)", example = "00000172")
    private String key;

    @Schema(description = "노드 표시명 (mcfCodeName)", example = "HEADER")
    private String title;

    @Schema(description = "부모 노드키 (mcfParentCode)", example = "LAYOUT")
    private String parentKey;

    @Schema(description = "트리 뎁스 레벨", example = "1")
    private Integer level;

    @Schema(description = "노드 상세 데이터")
    private AppMcfCodeDto data;

    @Schema(description = "하위 자식 노드 목록")
    private List<AppMcfCodeTreeDto> children;
}
