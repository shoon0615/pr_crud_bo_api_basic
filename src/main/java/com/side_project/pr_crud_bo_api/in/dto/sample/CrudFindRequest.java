/**
 * packageName  : com.side_project.pr_crud_bo_api.in.dto.sample
 * fileName     : CrudFindRequest
 * author       : SangHoon
 * date         : 2025-01-16
 * description  : 메뉴1 > 메뉴2 InDto(쿼리스트링(Query String))
 *                  쿼리스트링(Query String) -> url?param1=&param2=
 *                  @GetMapping 의 Rest API 는 쿼리스트링이라고 알고있음
 *                  기본 생성자(@NoArgsConstructor) 에 @Setter 적용하는 방식
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-16          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.in.dto.sample;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder
public class CrudFindRequest {

    /** 제목 */
    @NotBlank(message = "제목" + "{valid.not-blank}")
    @Size(min = 1)
    private String title;

    /** 내용 */
    @NotBlank(message = "내용" + "{valid.not-blank}")
    private String contents;

}
