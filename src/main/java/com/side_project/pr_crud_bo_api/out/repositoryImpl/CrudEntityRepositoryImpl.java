/**
 * packageName  : com.side_project.pr_crud_bo_api.out.repositoryImpl
 * fileName     : CrudEntityRepositoryImpl
 * author       : SangHoon
 * date         : 2025-01-09
 * description  : CRUD 테이블 관련 DB 작업 구현체
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-09          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.out.repositoryImpl;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.side_project.pr_crud_bo_api.common.enumeration.response.ResponseCode;
import com.side_project.pr_crud_bo_api.common.exception.BusinessException;
import com.side_project.pr_crud_bo_api.in.dto.CrudRequest;
import com.side_project.pr_crud_bo_api.out.dto.CrudResponse;
import com.side_project.pr_crud_bo_api.out.dto.QCrudResponse;
import com.side_project.pr_crud_bo_api.out.entity.CrudEntity;
import com.side_project.pr_crud_bo_api.out.repository.CrudEntityRepositoryCustom;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import static com.side_project.pr_crud_bo_api.out.entity.QCrudEntity.crudEntity;

//@Repository
@RequiredArgsConstructor
public class CrudEntityRepositoryImpl implements CrudEntityRepositoryCustom {

    private final JPAQueryFactory jpaQueryFactory;
    private final EntityManager em;

    @Override
    public CrudEntity findCrudEntity() {
        return jpaQueryFactory
                /*.select(
                        crudEntity.count()
                        , crudEntity.crudId
                        , crudEntity.title
                        , crudEntity.contents
                )*/
                .selectFrom(crudEntity)
//                .where(crudEntity.title.eq("제목3"))
//                .fetchOne();
                .fetchFirst();
    }

    @Override
    public List<CrudEntity> findAllCrudEntity() {
        return jpaQueryFactory
                .selectFrom(crudEntity)
                .fetch();
    }

    @Override
    public CrudResponse findCrudResponse(final CrudRequest request) {
        return Optional.ofNullable(jpaQueryFactory
                .select(new QCrudResponse(
                        crudEntity.title
                        , crudEntity.contents
                ))
                .from(crudEntity)
                .where(this.crudSearchCondition(request))
                .fetchFirst())
                .orElseThrow(() -> new BusinessException(ResponseCode.ErrorCode.FIND_ERROR));
    }

    @Override
    public List<CrudResponse> findAllCrudResponse(final CrudRequest request) {
        return this.findAllCrudResponse(request, false);
    }

    @Override
    public List<CrudResponse> findAllCrudResponse(final CrudRequest request, final boolean isOrElseThrow) {
        List<CrudResponse> result = jpaQueryFactory
                .select(new QCrudResponse(
                        crudEntity.title
                        , crudEntity.contents
                ))
                .from(crudEntity)
                .where(this.crudSearchCondition(request))
                .fetch();

        if (isOrElseThrow && CollectionUtils.isEmpty(result)) {
            throw new BusinessException(ResponseCode.ErrorCode.FIND_ERROR);
        }

        return result;
    }

    /** 인자의 null 체크(=StringUtils.hasText 역할로 수행) */
    private BooleanBuilder nullSafeBooleanBuilder(Supplier<BooleanExpression> supplier) {
        try {
            return new BooleanBuilder(supplier.get());
        } catch (IllegalArgumentException e) {
            return new BooleanBuilder();
        }
    }

    /** 제목 */
    /*private BooleanExpression titleEq(CrudRequest request) {
        return StringUtils.hasText(request.getTitle()) ? crudEntity.title.eq(request.getTitle()) : null;
    }*/
    private BooleanBuilder titleEq(CrudRequest request) {
        return nullSafeBooleanBuilder(() -> crudEntity.title.eq(request.getTitle()));
    }

    /** 내용 */
    private BooleanBuilder contentsEq(CrudRequest request) {
        return nullSafeBooleanBuilder(() -> crudEntity.contents.eq(request.getContents()));
    }

    /**
     * <pre>
     * 메뉴1 > 메뉴2 > 조회(목록)
     * (기존) 동적쿼리에서는 null 이 들어온다면 자연스럽게 SQL 이 해당 조건은 무시
     * (변경) BooleanBuilder 의 인자가 null 이면 catch 를 통해 빈 값을(무시), 존재한다면 new BooleanBuilder 로 연결하여 반환
     * </pre>
     * @method       : boardSearchCondition
     * @author       : SangHoon
     * @date         : 2025-01-18 PM 3:14
     *
     * @param request title, contents
     * @return BooleanBuilder
     */
    private BooleanBuilder crudSearchCondition(CrudRequest request) {
        return this.titleEq(request)
                .and(this.contentsEq(request));
    }

    // FETCH JOIN 예제
    /*@Override
    public List<CrudEntity> getCrudEntityFetchJoin() {
        return jpaQueryFactory
//                .select(new QCrudResponse())
                .selectFrom(crudEntity)
                .on(crudEntity.member.authority.eq(AuthorityStatus.valueOf("LEADER")))
                .leftJoin(crudEntity.member, memberEntity).fetchJoin()
                .fetch();
    }*/

    /** 수정(bulk 연산) */
//    @Override
    public long updateCrud(final CrudRequest request) {
        // 기본
        long updateCnt = jpaQueryFactory
                .update(crudEntity)
                .set(crudEntity.title, request.getTitle())
//                .where()
                .execute();

        // 동적(Dynamic) 쿼리 -> 하기 문법을 분리하긴 어려울듯함
//        JPAUpdateClause clause = new JPAUpdateClause(em, crudEntity);
        /*JPAUpdateClause clause = jpaQueryFactory.update(crudEntity);

        if (StringUtils.hasText(request.getTitle())) {
            clause.set(crudEntity.title, request.getTitle());
        }

        if (StringUtils.hasText(request.getContents())) {
            clause.set(crudEntity.contents, request.getContents());
        }

//        clause.where(crudEntity.title.eq(request.getTitle()));
        long updateCnt = clause.execute();*/

        // bulk 연산은 DB 에 직접 작업하기에 이후 반드시 영속성 context 와 일치 작업 필요(flush & clear) -> bulk 연산 이후 조회 시 변화 없는 것으로 보임
        em.flush();
        em.clear();
        return updateCnt;
    }

    /** 삭제(bulk 연산) */
    public long deleteCrud(final CrudRequest request) {
        long deleteCnt = jpaQueryFactory
                .delete(crudEntity)
//                .where()
                .execute();
        em.flush();
        em.clear();
        return deleteCnt;
    }

}
