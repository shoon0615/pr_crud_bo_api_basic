/**
 * packageName  : com.side_project.pr_crud_bo_api.basic
 * fileName     : CrudTests
 * author       : SangHoon
 * date         : 2025-01-08
 * description  :
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-08          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.basic;

import com.fasterxml.jackson.core.type.TypeReference;
import com.side_project.pr_crud_bo_api.in.dto.CrudRequest;
import com.side_project.pr_crud_bo_api.in.service.CrudService;
import com.side_project.pr_crud_bo_api.out.entity.CrudEntity;
import com.side_project.pr_crud_bo_api.out.repository.CrudEntityRepository;
import com.side_project.pr_crud_bo_api.util.utils.ObjectMapperUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@ExtendWith(SpringExtension.class)
@SpringBootTest
@ActiveProfiles("local")
public class CrudTests {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private CrudService crudService;

    @Autowired
    private CrudEntityRepository crudEntityRepository;

    private final String title = "제목";
    private final String contents = "내용";

    @Test
    @DisplayName("조회(단건)")
    @Transactional(readOnly = true)
    public void findByCrud() {
        // given
//        Long id = 1L;

        // when
//        Optional<CrudEntity> entity = crudEntityRepository.findById(id);

        // then
//        entity.get();
        CrudEntity entity = crudEntityRepository.findFirstByOrderByCrudIdDesc();

        log.info("entity: {}", entity);
    }

    @Test
    @DisplayName("조회(다건)")
    @Transactional(readOnly = true)
    public void findAllCrud() {
        List<CrudEntity> result = crudEntityRepository.findAll();
        result.forEach(System.out::println);
    }

    @Test
    @DisplayName("입력(단건)")
    @Transactional      // 사용 시 작업 후 자동 롤백
    public void insertCrud() {
//        long count = crudEntityRepository.count();
        CrudRequest request = CrudRequest.builder()
//                .title(title.concat(String.valueOf(count)))
                .title(title)
                .contents(contents)
                .build();

        CrudEntity entity = ObjectMapperUtils.typeConvert(request, new TypeReference<>() {});
        CrudEntity result = crudEntityRepository.save(entity);

        Assertions.assertEquals(title, result.getTitle());
        Assertions.assertEquals(contents, result.getContents());
    }

    @Test
    @DisplayName("입력(다건)")
    @Transactional
    public void insertCrudList() {
        int length = 5;
        long count = crudEntityRepository.count() + 1;
        log.info("count: {}", count - 1);

        List<CrudRequest> list = new ArrayList<>();
        for(int i=1;i<=length;i++) {
            CrudRequest request = CrudRequest.builder()
                    .title(title.concat(String.valueOf(count + i)))
                    .contents(contents.concat(String.valueOf(count + i)))
                    .build();
            list.add(request);
        }
        List<CrudEntity> request = ObjectMapperUtils.typeConvert(list, new TypeReference<>() {});

        // 벌크 연산
        /*String sql = "INSERT INTO team (title, contents) VALUES (?, ?)";
        jdbcTemplate.batchUpdate(sql,
                request,
                request.size(),
                (PreparedStatement ps, CrudEntity entity) -> {
                    ps.setString(1, entity.getTitle());
                    ps.setString(2, entity.getContents());
                });
        request.clear();*/

        List<CrudEntity> result = crudEntityRepository.saveAll(request);
        log.info("result: {}", result.size());

        long check = crudEntityRepository.count();
        log.info("check: {}", check);

        Assertions.assertEquals(list.size(), result.size());
        Assertions.assertNotEquals(count, check);
//        result.forEach(System.out::println);
    }

    @Test
    @DisplayName("수정(단건)")
    @Transactional
    public void updateCrud() {
        CrudRequest request = CrudRequest.builder()
                .title(title.concat(" 수정"))
                .contents(contents.concat(" 수정"))
                .build();
        log.info("request: {}", request);

        CrudEntity entity = crudEntityRepository.findFirstByOrderByCrudIdDesc();
        log.info("[before] entity: {}", entity);

        entity.update(request);
//        CrudEntity result = crudEntityRepository.findByIdOrElseThrow(entity.getCrudId());
        CrudEntity result = crudEntityRepository.findById(entity.getCrudId()).orElse(null);
        log.info("result: {}", result);
        log.info("[after] entity: {}", entity);

        Assertions.assertEquals(request.getTitle(), result.getTitle());
        Assertions.assertEquals(request.getContents(), result.getContents());
    }

    @Test
    @DisplayName("수정(단건) - merge")
    @Transactional
    public void updateCrud2() {
        CrudRequest request = CrudRequest.builder()
                .title(title.concat(" 수정"))
                .contents(contents.concat(" 수정"))
                .build();
        log.info("request: {}", request);

        CrudEntity entity = crudEntityRepository.findFirstByOrderByCrudIdDesc();
        log.info("[before] entity: {}", entity);

//        CrudEntity params = ObjectMapperUtils.typeConvert(request, new TypeReference<>() {});
        CrudEntity params = CrudEntity.builder()
                .crudId(entity.getCrudId())
                .title(request.getTitle())
                .contents(request.getContents())
                .build();
        CrudEntity result = crudEntityRepository.save(params);
        log.info("result: {}", result);

        CrudEntity check = crudEntityRepository.findById(entity.getCrudId()).orElse(null);
        log.info("[after] entity: {}", check);

        Assertions.assertEquals(request.getTitle(), check.getTitle());
        Assertions.assertEquals(request.getContents(), check.getContents());
    }

    @Test
    @DisplayName("수정(다건)")
    @Transactional
    public void updateCrudList() {

    }

    @Test
    @DisplayName("삭제(단건)")
    @Transactional
    public void deleteCrud() {
        CrudEntity entity = crudEntityRepository.findFirstByOrderByCrudIdDesc();
        log.info("entity: {}", entity);

        crudEntityRepository.deleteById(entity.getCrudId());
        CrudEntity result = crudEntityRepository.findById(entity.getCrudId()).orElse(null);
        log.info("result: {}", result);

        Assertions.assertNull(result);
    }

    @Test
    @DisplayName("삭제(다건)")
    @Transactional
    public void deleteCrudList() {

    }

}
