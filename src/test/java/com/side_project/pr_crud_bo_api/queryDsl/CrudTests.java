/**
 * packageName  : com.side_project.pr_crud_bo_api.queryDsl
 * fileName     : CrudTests
 * author       : SangHoon
 * date         : 2025-01-09
 * description  :
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-09          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.queryDsl;

import com.side_project.pr_crud_bo_api.common.enumeration.BaseDictionary;
import com.side_project.pr_crud_bo_api.in.dto.CrudRequest;
import com.side_project.pr_crud_bo_api.out.dto.CrudResponse;
import com.side_project.pr_crud_bo_api.out.entity.CrudEntity;
import com.side_project.pr_crud_bo_api.out.repository.CrudEntityRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@ExtendWith(SpringExtension.class)
@SpringBootTest
@ActiveProfiles("local")
public class CrudTests {

    @Autowired
    private CrudEntityRepository crudEntityRepository;

    @Test
//    @DisplayName(BaseDictionary.FIND)
    @DisplayName("조회(단건) - 테스트")
    @Transactional(readOnly = true)
    public void getCrudEntity() {
        CrudEntity entity = crudEntityRepository.findCrudEntity();
        log.info("entity: {}", entity);
    }

    @Test
    @DisplayName("조회(목록) - 테스트")
    @Transactional(readOnly = true)
    public void getAllCrudEntity() {
        List<CrudEntity> result = crudEntityRepository.findAllCrudEntity();
        result.forEach(System.out::println);
    }

    @Test
    @DisplayName("조회(Dto) - 테스트")
    @Transactional(readOnly = true)
    public void getCrudResponse() {
        CrudRequest request = CrudRequest.builder().title("제목2").contents("내용2").build();
        CrudResponse result = crudEntityRepository.findCrudResponse(request);
        log.info("result: {}", result);
    }

}
