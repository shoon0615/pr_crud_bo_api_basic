/**
 * packageName  : com.side_project.pr_crud_bo_api.out.dto
 * fileName     : CrudResponse
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 OutDto
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.out.dto;

import com.querydsl.core.annotations.QueryProjection;
import lombok.*;

/*@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@SuperBuilder*/
@Getter
@ToString(callSuper = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CrudResponse {

    /** 제목 */
    private String title;

    /** 내용 */
    private String contents;

    @Builder
    @QueryProjection
    public CrudResponse(String title, String contents) {
        this.title = title;
        this.contents = contents;
    }

}
