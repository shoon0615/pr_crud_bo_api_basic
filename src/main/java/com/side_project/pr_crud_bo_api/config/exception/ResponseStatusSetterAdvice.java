/**
 * packageName  : com.side_project.pr_crud_bo_api.config.exception
 * fileName     : ResponseStatusSetterAdvice
 * author       : SangHoon
 * date         : 2025-01-20
 * description  : ApiRecord 반환 객체 최종 확인 및 추가 처리
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-20          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.config.exception;

import com.side_project.pr_crud_bo_api.common.dto.sample.ApiRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@Slf4j
@RestControllerAdvice
public class ResponseStatusSetterAdvice implements ResponseBodyAdvice<ApiRecord<?>> {

    /** beforeBodyWrite 활성화 여부 */
    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        return false;   // default
//        return returnType.getParameterType() == ApiRecord.class;
    }

    /** ApiRecord 일 경우, header(status) 에 httpStatus 인자값 적용(ResponseEntity 와 동일) */
    @Override
    public ApiRecord<?> beforeBodyWrite(
            ApiRecord body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response
    ) {
        HttpStatus status = body.httpStatus();
        response.setStatusCode(status);

        return body;
    }
}
