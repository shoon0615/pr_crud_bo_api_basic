/**
 * packageName  : com.side_project.pr_crud_bo_api.in.serviceImpl
 * fileName     : CrudServiceImpl
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 ServiceImpl(구현체)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.in.serviceImpl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.side_project.pr_crud_bo_api.common.dto.ApiResponse;
import com.side_project.pr_crud_bo_api.common.exception.BusinessException;
import com.side_project.pr_crud_bo_api.in.dto.CrudRequest;
import com.side_project.pr_crud_bo_api.in.service.CrudService;
import com.side_project.pr_crud_bo_api.out.dto.CrudResponse;
import com.side_project.pr_crud_bo_api.out.entity.CrudEntity;
import com.side_project.pr_crud_bo_api.out.repository.CrudEntityRepository;
import com.side_project.pr_crud_bo_api.util.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.side_project.pr_crud_bo_api.common.enumeration.response.ResponseCode.ErrorCode;

@Slf4j
@Service
@RequiredArgsConstructor
public class CrudServiceImpl implements CrudService {

    private final CrudEntityRepository crudEntityRepository;

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<ApiResponse<CrudResponse>> findByCrud(final Long id) {
//        CrudEntity entity = crudEntityRepository.findById(id).orElse(null);
        CrudEntity entity = crudEntityRepository.findByIdOrElseThrow(id);
        CrudResponse response = ObjectMapperUtils.typeConvert(entity, new TypeReference<>() {});
        return ApiResponse.ok(response);
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<ApiResponse<List<CrudResponse>>> findAllCrud(final CrudRequest request) {
        /*
            [ DTO 변환 ]
            0. JpaRepository 에서 직접 작업
            1. toEntity
            2. 정적 팩토리 메소드
            3. Mapstruct
            4. ObjectMapper(리플렉션으로 인한 성능 저하 이슈) -> TODO: 임시로 채택
         */
        /*List<CrudEntity> entity = crudEntityRepository.findAll();
        List<CrudResponse> response = ObjectMapperUtils.typeConvert(entity, new TypeReference<>() {});*/

        List<CrudResponse> response = crudEntityRepository.findAllCrudResponse(request);
        return ApiResponse.ok(response);
    }

    @Override
    @Transactional
    public ResponseEntity<ApiResponse<Object>> insertCrud(final CrudRequest request) {
        try {
            CrudEntity params = ObjectMapperUtils.typeConvert(request, new TypeReference<>() {});
            CrudEntity result = crudEntityRepository.save(params);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.SAVE_ERROR);
        }
        return ApiResponse.ok();
    }

    // 더티 체킹은 transaction 이 commit 될 때 실행되므로 1. AOP, 2. request 에서 Valid, 3. em.flush -> em.clear 사용 필요
    @Override
    @Transactional
    public ResponseEntity<ApiResponse<Object>> updateCrud(final Long id, final CrudRequest request) {
        try {
            CrudEntity entity = crudEntityRepository.findByIdOrElseThrow(id);
            CrudEntity result = entity.update(request);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.SAVE_ERROR);
        }
        return ApiResponse.ok();
    }

    @Override
    @Transactional
    public ResponseEntity<ApiResponse<Object>> deleteCrud(final Long id) {
        try {
            crudEntityRepository.findByIdOrElseThrow(id);
            crudEntityRepository.deleteById(id);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.DELETE_ERROR);
        }
        return ApiResponse.ok();
    }
}
