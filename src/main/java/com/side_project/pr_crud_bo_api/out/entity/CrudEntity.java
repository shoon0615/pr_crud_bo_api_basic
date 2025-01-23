/**
 * packageName  : com.side_project.pr_crud_bo_api.out.entity
 * fileName     : CrudEntity
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : CRUD 테이블 Entity
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.out.entity;

import com.side_project.pr_crud_bo_api.in.dto.CrudRequest;
import com.side_project.pr_crud_bo_api.common.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Comment;

@Getter
@ToString(callSuper = true)
@Table(name="crud_entity")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@AllArgsConstructor(access = AccessLevel.PRIVATE)
//@Builder
public class CrudEntity extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Comment("게시판 ID")
    private Long crudId;

    /*@Id
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    private String crud_id;*/

    @Comment("제목")
    @Column(length = 500, nullable = false)
    private String title;

    @Comment("내용")
//    @Column(columnDefinition = "TEXT", nullable = false)    // TEXT 형식(길이 제한 없음)
    @Column(nullable = false)
    private String contents;

    @Comment("조회 수")
    @ColumnDefault("0")
//    @Builder.Default()
    private int hits = 0;

    /*@Comment("회원 ID")
    @Column(name = "MEMBER_ID")
    private Long mbId;

    @ManyToOne(fetch = FetchType.LAZY, targetEntity = Member.class)
    @JoinColumn(name = "MEMBER_ID", insertable = false, updatable = false)
//    @JoinColumn(name = "MEMBER_ID", nullable = false, foreignKey = @ForeignKey(ConstraintMode.NO_CONSTRAINT))
    private Member member;*/

    @Builder
    public CrudEntity(Long crudId, String title, String contents) {
        this.crudId = crudId;
        this.title = title;
        this.contents = contents;
    }

    /** 수정(Dirty Checking) */
    public CrudEntity update(CrudRequest request) {
        // 객체 구조가 복잡/중첩된 경우 안될 수 있기에 확인 필요 -> 얕은 복사
//        BeanUtils.copyProperties(request, this);

        /*if (!StringUtils.EMPTY.equals(StringUtils.defaultString(request.getTitle()))) {
            this.title = request.getTitle();
        }
        if (!StringUtils.EMPTY.equals(StringUtils.defaultString(request.getContents()))) {
            this.contents = request.getContents();
        }*/

        this.title = request.getTitle();
        this.contents = request.getContents();
        return this;
    }

    /** 삭제 */
    public CrudEntity delete() {
        return this.delete(false);
    }

    /** 삭제(Dirty Checking) */
    private CrudEntity delete(boolean deleteYn) {
        this.deleteYn = deleteYn;
        return this;
    }

    /*@Override
    public String toString() {
        return new ReflectionToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE)
//                .setExcludeFieldNames("member")
                .toString();
    }*/

}
