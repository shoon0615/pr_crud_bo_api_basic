/**
 * packageName  : com.side_project.pr_crud_bo_api.in.dto.sample
 * fileName     : CrudSaveRequest
 * author       : SangHoon
 * date         : 2025-01-16
 * description  : 메뉴1 > 메뉴2 InDto(@Valid @RequestBody)
 *                  @PostMapping 의 Rest API 가 @RequestBody 라고 알고있음
 *                  기본 생성자(@NoArgsConstructor) 에 리플렉션하는 방식
 *                  하지만 @Setter 미사용 및 final 을 적용하여 불변한 컴팩트 생성자로 만들기 위해
 *                  @JsonCreator 로 기본 생성자 방식을 대체(원래 final 필드 존재 시 @NoArgsConstructor 사용 불가)
 *
 *                  !!추후 주의사항 확인 필요!!
 *                  https://green-bin.tistory.com/80
 *                  https://findmypiece.tistory.com/347
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-16          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.in.dto.sample;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString(callSuper = true)
public class CrudSaveRequest {

    /** 제목 */
    @NotBlank(message = "제목" + "{valid.not-blank}")
    @Size(min = 1)
    private final String title;

    /** 내용 */
    @NotBlank(message = "내용" + "{valid.not-blank}")
    private final String contents;

    @Builder
    @JsonCreator
//    private CrudRequest(
    protected CrudSaveRequest(
//            @JsonProperty("title") String title,
            @JsonProperty String title,
            @JsonProperty String contents
    ) {
        this.title = title;
        this.contents = contents;
    }

}