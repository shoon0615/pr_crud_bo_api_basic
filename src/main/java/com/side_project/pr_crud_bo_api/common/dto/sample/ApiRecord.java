/**
 * packageName  : com.side_project.pr_crud_bo_api.common.dto.sample
 * fileName     : ApiRecord
 * author       : SangHoon
 * date         : 2025-01-18
 * description  : ResponseEntity 의 커스텀 반환 라이브러리(record)
 *
 *                  [출처] https://velog.io/@tkdwns414/Spring-Boot-공통-응답용-ApiResponse-만들기
 *                  [출처] https://velog.io/@tkdwns414/공통-응답용-ApiResponse-수정하기
 *                  [출처] https://leeeeeyeon-dev.tistory.com/81
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-18          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.common.dto.sample;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.http.HttpStatus;
import org.springframework.lang.Nullable;

//import static com.side_project.pr_crud_bo_api.common.enumeration.response.ResponseCode.ErrorCode;

/**
 * @param httpStatus status(header)
 * @param success api 성공 여부
 * @param message 메시지
 * @param data 정보(데이터)
 * @param error 에러 정보
 * @param <T> Object.class
 */
public record ApiRecord<T>(
        @JsonIgnore
        HttpStatus httpStatus,
        boolean success,
        @Nullable String message,
        @Nullable T data,
        @Nullable ErrorRecord error
//        LocalDateTime timestamp = LocalDateTime.now()
) {
    public static <T> ApiRecord<T> ok(@Nullable final T data) {
        return new ApiRecord<>(HttpStatus.OK, true, HttpStatus.OK.name(), data, null);
    }

    /*public static <T> ApiRecord<T> fail(@NotNull final ErrorCode e) {
        return new ApiRecord<>(e.getStatus(), false, e.getMessage(), null, ErrorRecord.of(e));
    }*/
}
