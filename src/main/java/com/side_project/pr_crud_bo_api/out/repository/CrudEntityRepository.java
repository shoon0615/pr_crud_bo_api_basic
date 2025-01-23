/**
 * packageName  : com.side_project.pr_crud_bo_api.out.repository
 * fileName     : CrudEntityRepository
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : CRUD 테이블 관련 DB 작업(JPQL)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-08          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.out.repository;

import com.side_project.pr_crud_bo_api.out.entity.CrudEntity;
import com.side_project.pr_crud_bo_api.common.repository.JpaRepositoryExtension;

import java.util.Optional;

public interface CrudEntityRepository extends JpaRepositoryExtension<CrudEntity, Long>, CrudEntityRepositoryCustom {

    // 두개가 동일한 기능 수행
    /** TOP 1 조회(id 내림차순) */
    CrudEntity findFirstByOrderByCrudIdDesc();

    /** TOP 1 조회(id 내림차순) */
    Optional<CrudEntity> findTop1ByOrderByCrudIdDesc();

}
