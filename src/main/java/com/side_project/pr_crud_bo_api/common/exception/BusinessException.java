/**
 * packageName  : com.side_project.pr_crud_bo_api.common.exception
 * fileName     : BusinessException
 * author       : SangHoon
 * date         : 2025-01-20
 * description  : 사이드용 custom Exception
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-20          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.common.exception;

import com.side_project.pr_crud_bo_api.common.enumeration.response.ResponseCode;
import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {

//    public BusinessException(BaseCode errorCode) {    // 테스트 성공했으나 ErrorCode 로만 타입 제한
    public BusinessException(ResponseCode.ErrorCode errorCode) {
        super(errorCode.getMessage());
    }

    public BusinessException(String errorMessage) {
        super(errorMessage);
    }

}
