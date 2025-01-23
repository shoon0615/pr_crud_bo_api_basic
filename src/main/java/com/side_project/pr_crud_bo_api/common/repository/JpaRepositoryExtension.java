/**
 * packageName  : com.side_project.pr_crud_bo_api.common.repository
 * fileName     : JpaRepositoryExtension
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : JpaRepository 사용 시 추가 기능 제공
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.common.repository;

import com.side_project.pr_crud_bo_api.common.exception.BusinessException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import static com.side_project.pr_crud_bo_api.common.enumeration.response.ResponseCode.ErrorCode;

@NoRepositoryBean
public interface JpaRepositoryExtension<T, ID> extends JpaRepository<T, ID> {

    /**
     * Retrieves an entity by its id.<br/>
     * If a value is present, returns the value, otherwise throws NoSuchElementException.
     * @method       : findByIdOrElseThrow
     * @author       : SangHoon
     * @date         : 2025-01-07 PM 3:35
     */
    default T findByIdOrElseThrow(ID id) {
//        return this.findByIdOrElseThrow(id, id + " 는(은) 존재하지 않는 ID 입니다.");     // 보안 상 제거(default: "No value present")
        return findById(id).orElseThrow(() -> new BusinessException(ErrorCode.FIND_ERROR));
    }

    default T findByIdOrElseThrow(ID id, String errorMessage) {
        /*
            IllegalArgumentException    : 부적절한 인자
            IllegalStateException       : 부적절한 상태
            NoSuchElementException      : Optional 에서 가져올 요소가 없는 경우
            BusinessException           : custom Exception
         */
        return findById(id).orElseThrow(() -> new BusinessException(errorMessage));
    }

//    default List<T> findAllByRequest(I request) { ... }

//    T findFirstByOrderByCrudIdDesc();
//    Optional<T> findTop1ByOrderByIdDesc();

}
