/**
 * packageName  : com.side_project.pr_crud_bo_api.in.service
 * fileName     : CrudService
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 Service
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.in.service;

import com.side_project.pr_crud_bo_api.in.dto.CrudRequest;
import com.side_project.pr_crud_bo_api.out.dto.CrudResponse;
import com.side_project.pr_crud_bo_api.common.dto.ApiResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CrudService {

    /** 조회(단건) */
    ResponseEntity<ApiResponse<CrudResponse>> findByCrud(Long id);

    /** 조회(목록) */
    ResponseEntity<ApiResponse<List<CrudResponse>>> findAllCrud(CrudRequest request);

    /** 저장(입력/수정) */
//    ResponseEntity<ApiResponse<Object>> saveCrud(CrudRequest request);

    /** 입력 */
    ResponseEntity<ApiResponse<Object>> insertCrud(CrudRequest request);

    /** 수정 */
    ResponseEntity<ApiResponse<Object>> updateCrud(Long id, CrudRequest request);

    /** 삭제 */
    ResponseEntity<ApiResponse<Object>> deleteCrud(Long id);

}
