/**
 * packageName  : com.side_project.pr_crud_bo_api.common.dto.sample
 * fileName     : ErrorRecord
 * author       : SangHoon
 * date         : 2025-01-18
 * description  : ApiResponse 의 error 파트 담당(record)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-19          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.common.dto.sample;

import jakarta.validation.constraints.NotNull;

//import static com.side_project.pr_crud_bo_api.common.enumeration.response.ResponseCode.ErrorCode;

/**
 * @param code
 * @param message
 */
public record ErrorRecord(
        @NotNull int code,
        @NotNull String message
) {

    /*public static ErrorRecord of(ErrorCode errorCode) {
        return new ErrorRecord(errorCode.getCode(), errorCode.getMessage());
    }*/

}
