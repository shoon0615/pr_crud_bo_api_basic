/**
 * packageName  : com.side_project.pr_crud_bo_api.common.entity
 * fileName     : BaseEntity
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 공통 User + Date 컬럼 Listener
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.common.entity;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity extends BaseTimeEntity {

    /*@CreatedBy
    @Comment("생성자")
    @Column(updatable = false)
//    private Long createdBy;
    protected String createdBy;

    @LastModifiedBy
    @Comment("수정자")
    protected String modifiedBy;*/

}
