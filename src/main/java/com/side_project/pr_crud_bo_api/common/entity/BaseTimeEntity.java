/**
 * packageName  : com.side_project.pr_crud_bo_api.common.entity
 * fileName     : BaseTimeEntity
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 공통 Date 컬럼 Listener
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.common.entity;

import com.side_project.pr_crud_bo_api.common.converter.BooleanToYnConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Comment;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseTimeEntity {

    /*@Comment("삭제 여부")
    @Column(nullable = false)
    @ColumnDefault("'N'")
    protected String deleteYn = "N";*/

    @Comment("삭제 여부")
    @Column(nullable = false)
    @ColumnDefault("'N'")
    @Convert(converter = BooleanToYnConverter.class)
    protected Boolean deleteYn = false;

    @CreatedDate
    @Comment("생성 일자")
    @Column(nullable = false, updatable = false)
    protected LocalDateTime createdDate;

    @LastModifiedDate
    @Comment("수정 일자")
    protected LocalDateTime modifiedDate;

    /*@Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }*/

}
