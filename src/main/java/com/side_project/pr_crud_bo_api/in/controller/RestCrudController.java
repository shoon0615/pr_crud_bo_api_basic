/**
 * packageName  : com.side_project.pr_crud_bo_api.in.controller
 * fileName     : RestCrudController
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 RestController
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.in.controller;

import com.side_project.pr_crud_bo_api.common.dto.groups.FindGroup;
import com.side_project.pr_crud_bo_api.common.dto.groups.InsertGroup;
import com.side_project.pr_crud_bo_api.common.dto.groups.UpdateGroup;
import com.side_project.pr_crud_bo_api.in.dto.CrudRequest;
import com.side_project.pr_crud_bo_api.in.service.CrudService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/crud")
public class RestCrudController {

    private final CrudService crudService;

    /**
     * 조회(단건)
     * @method       : findByCrud
     * @author       : SangHoon
     * @date         : 2025-01-08 AM 2:56
     */
    @GetMapping("/{id}")
    public ResponseEntity findByCrud(@PathVariable final Long id) {
        return crudService.findByCrud(id);
    }

    /**
     * 조회(목록)
     * @method       : findAllCrud
     * @author       : SangHoon
     * @date         : 2025-01-08 AM 2:56
     */
    @GetMapping
    public ResponseEntity findAllCrud(@Validated(FindGroup.class) final CrudRequest request) {
        return crudService.findAllCrud(request);
    }

    /**
     * 입력
     * @method       : insertCrud
     * @author       : SangHoon
     * @date         : 2025-01-08 AM 2:56
     */
    @PostMapping
    public ResponseEntity insertCrud(@Validated(InsertGroup.class) @RequestBody final CrudRequest request) {
        return crudService.insertCrud(request);
    }

    /**
     * 수정(전체) -> merge??
     * @method       : saveCrud
     * @author       : SangHoon
     * @date         : 2025-01-08 AM 2:56
     */
    /*@PatchMapping
    public ResponseEntity saveCrud(@Valid @RequestBody final CrudRequest request) {
        return crudService.saveCrud(request);
    }*/

    /**
     * 수정(일부)
     * @method       : updateCrud
     * @author       : SangHoon
     * @date         : 2025-01-08 AM 2:56
     */
    @PutMapping("/{id}")
    public ResponseEntity updateCrud(@PathVariable final Long id, @Validated(UpdateGroup.class) @RequestBody final CrudRequest request) {
        return crudService.updateCrud(id, request);
    }

    /**
     * 삭제
     * @method       : deleteCrud
     * @author       : SangHoon
     * @date         : 2025-01-08 AM 2:56
     */
    @DeleteMapping("/{id}")
    public ResponseEntity deleteCrud(@PathVariable final Long id) {
        return crudService.deleteCrud(id);
    }

}
