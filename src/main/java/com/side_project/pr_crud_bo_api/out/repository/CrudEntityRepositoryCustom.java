/**
 * packageName  : com.side_project.pr_crud_bo_api.out.repository
 * fileName     : CrudEntityRepositoryCustom
 * author       : SangHoon
 * date         : 2025-01-09
 * description  : CRUD 테이블 관련 DB 작업(QueryDSL)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-09          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.out.repository;

import com.side_project.pr_crud_bo_api.in.dto.CrudRequest;
import com.side_project.pr_crud_bo_api.out.dto.CrudResponse;
import com.side_project.pr_crud_bo_api.out.entity.CrudEntity;

import java.util.List;
import java.util.Optional;

public interface CrudEntityRepositoryCustom {

    /** 조회(단건) */
    CrudEntity findCrudEntity();

    /** 조회(목록) */
    List<CrudEntity> findAllCrudEntity();

    /** 조회(단건 - Dto) */
    CrudResponse findCrudResponse(CrudRequest request);

    /** 조회(목록 - Dto) */
    List<CrudResponse> findAllCrudResponse(CrudRequest request);
    List<CrudResponse> findAllCrudResponse(CrudRequest request, boolean isOrElseThrow);

    /** 수정(bulk 연산) */
//    long updateCrud(CrudRequest request);

    /** 삭제(bulk 연산) */
//    long deleteCrud(CrudRequest request);

}
