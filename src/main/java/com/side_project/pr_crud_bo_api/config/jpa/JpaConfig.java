/**
 * packageName  : com.side_project.pr_crud_bo_api.config.jpa
 * fileName     : JpaConfig
 * author       : SangHoon
 * date         : 2025-01-09
 * description  : JPA 의 환경설정 구성
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-09          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.config.jpa;

import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;

import java.util.Optional;
import java.util.UUID;

@Configuration
//@EnableJpaAuditing
public class JpaConfig {

    // DB 사용을 위한 주요 인터페이스 주입(@Autowired 안됨)
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * JPAQueryFactory 를 bean 으로 구성해 EntityManager 선언을 생략 가능
     * @method       : jpaQueryFactory
     * @author       : SangHoon
     * @date         : 2025-01-09 AM 1:26
     */
    @Bean
    public JPAQueryFactory jpaQueryFactory() {
        return new JPAQueryFactory(entityManager);
    }

    /** (TDD) https://hellorennon.tistory.com/9 참조 */

    /**
     * DB 의 등록자/수정자 자동 처리(로그인 정보에서 ID 추출)
     * @method       : auditorProvider
     * @author       : SangHoon
     * @date         : 2025-01-09 AM 1:26
     */
    /*@Bean
    public AuditorAware<Long> auditorProvider() {
        return new AuditorAwareImpl();
    }*/

    /**
     * (임시) 실무에서는 세션 정보나 스프링 시큐리티 로그인 정보에서 ID를 받음
     * @method       : auditorProvider
     * @author       : SangHoon
     * @date         : 2025-01-09 AM 1:26
     */
    @Bean
    public AuditorAware<String> auditorProvider(){
        return () -> Optional.of(UUID.randomUUID().toString());
    }

}

