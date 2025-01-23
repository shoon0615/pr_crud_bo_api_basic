/**
 * packageName  : com.side_project.pr_crud_bo_api.common.enumeration
 * fileName     : BaseDictionary
 * author       : SangHoon
 * date         : 2025-01-23
 * description  : 어노테이션 및 기본 설정에 필요한 값들 초기화용
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-23          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.common.enumeration;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class BaseDictionary {

    // 추후 구조가 너무 복잡해질 경우 리팩토링 필요
    /*public static final class Group {
        public static final String SUCCESS_CODE = "200";
    }*/

    public static final String SUCCESS_CODE = "200";
    public static final String SUCCESS = "성공";
    public static final String ERROR = "실패";

    public static final String FIND = "조회(단건)";
    public static final String FIND_ALL = "조회(목록)";
    public static final String INSERT = "입력";
    public static final String UPDATE = "수정";
    public static final String DELETE = "삭제";

}
