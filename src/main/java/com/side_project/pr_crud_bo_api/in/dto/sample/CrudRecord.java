/**
 * packageName  : com.side_project.pr_crud_bo_api.in.dto.sample
 * fileName     : CrudRecord
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 InDto(Record)
 *                  Record 자체 및 모든 인자는 final 필드이며, 내부에 변수 및 메소드 선언 불가(static 으로는 가능)
 *                  상속이 불가능(인터페이스는 가능)
 *                  @Getter, @hashCode, @equals, @toString 등의 메소드 내부 탑재
 *                  필드 조회 시 record.getColumn() 이 아닌 record.column() 으로 조회
 *                  @Validated 관련 어노테이션 사용 가능, @RequestBody 에 사용 가능
 *                  JAVA16 부터 본격적으로 도입되었기에 JAVA17 이상부터 사용 권장
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.in.dto.sample;

import com.side_project.pr_crud_bo_api.out.entity.CrudEntity;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import org.hibernate.validator.constraints.Length;

/**
 * @param title 제목
 * @param contents 내용
 */
@Builder
public record CrudRecord(
        @NotBlank(message = "제목은 공백일 수 없습니다.")
        @Length(min = 1)
        String title,           // 제목

        @NotBlank(message = "내용은 필수 입력 사항입니다.")
        String contents         // 내용
) {
    // Alt + Insert 단축키 : 생성자
    public CrudRecord(CrudEntity entity) {
        this(
                entity.getTitle(),
                entity.getContents()
        );
    }

    public CrudEntity toEntity() {
        return CrudEntity.builder()
                .title(this.title)
                .contents(this.contents)
                .build();
    }
}
