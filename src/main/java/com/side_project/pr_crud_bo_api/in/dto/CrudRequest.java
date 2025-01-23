/**
 * packageName  : com.side_project.pr_crud_bo_api.in.dto
 * fileName     : CrudRequest
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 InDto
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.in.dto;

import com.side_project.pr_crud_bo_api.common.dto.groups.AllGroup;
import com.side_project.pr_crud_bo_api.common.dto.groups.InsertGroup;
import com.side_project.pr_crud_bo_api.common.dto.groups.UpdateGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/*@Getter
@ToString(callSuper = true)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@JsonCreator*/
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder
public class CrudRequest {

    /** 제목 */
    @NotBlank(groups = { InsertGroup.class, UpdateGroup.class }, message = "제목" + "{valid.not-blank}")
    @Size(groups = AllGroup.class, min = 1)
    private String title;

    /** 내용 */
    @NotBlank(groups = { InsertGroup.class, UpdateGroup.class }, message = "내용" + "{valid.not-blank}")
    private String contents;

}