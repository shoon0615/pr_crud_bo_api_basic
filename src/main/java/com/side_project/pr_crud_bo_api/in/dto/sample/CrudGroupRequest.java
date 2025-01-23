/**
 * packageName  : com.side_project.pr_crud_bo_api.in.dto.sample
 * fileName     : CrudGroupRequest
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 InDto(@Validated(groups = {})
 *                  @Valid 및 @Validated 에 groups 가 있을 경우, groups 가 존재하는 인자의 유효성만 검증
 *                  @Valid 및 @Validated 에 groups 가 없을 경우, groups 가 존재하지 않는 인자의 유효성만 검증
 *                  즉, groups 사용 시 모든 인자에 AllGroup.class 적용 필수
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.in.dto.sample;

import com.side_project.pr_crud_bo_api.common.dto.groups.AllGroup;
import com.side_project.pr_crud_bo_api.common.dto.groups.FindGroup;
import com.side_project.pr_crud_bo_api.common.dto.groups.InsertGroup;
import com.side_project.pr_crud_bo_api.common.dto.groups.UpdateGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@ToString(callSuper = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class CrudGroupRequest {

    /** 제목 */
    @NotBlank(groups = { InsertGroup.class, UpdateGroup.class }, message = "제목" + "{valid.not-blank}")
    @Size(groups = { AllGroup.class }, min = 1)
    private String title;

    /** 내용 */
    @NotBlank(groups = FindGroup.class, message = "내용" + "{valid.not-blank}")
    private String contents;

}