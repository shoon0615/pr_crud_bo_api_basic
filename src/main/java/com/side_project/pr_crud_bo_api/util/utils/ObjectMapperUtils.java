/**
 * packageName  : com.side_project.pr_crud_bo_api.util.utils
 * fileName     : ObjectMapperUtils
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : ObjectMapper 는 내부적으로 초기화 작업이 많아 매번 객체 생성 시 성능 이슈가 있어 싱글톤 방식으로 개선
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_bo_api.util.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * (JAVA 가 기준이 됨)
 * 직렬화 : Java -> JSON [writeValue]
 * 역직렬화 : JSON -> Java [readValue]
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ObjectMapperUtils {

    // alibaba 의 FastJson2 라이브러리 사용 시 성능 20% 상승??
    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        mapper.registerModule(new JavaTimeModule());            // LocalDate 관련 직렬화/역직렬화(@JsonFormat 적용)
//        mapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);        // 직렬화 시 null 이나 빈 값 포함 안함
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);     // 매칭되지 않는 변수가 있어도 에러 무시
        mapper.enable(SerializationFeature.INDENT_OUTPUT);      // 콘솔에 출력 시 가독성있게 JSON 포맷팅
    }

    public static String serialization(Object object) throws JsonProcessingException {
        return mapper.writeValueAsString(object);
    }

    public static <T> T deserialization(String jsonText, Class<T> valueType) throws JsonProcessingException {
        return (T) mapper.readValue(jsonText, valueType);
    }

    public static <T> T typeConvert(Object object, Class<T> convertType){
        return (T) mapper.convertValue(object, convertType);
    }

    public static <T> T typeConvert(Object object, TypeReference<T> toValueTypeRef) {
        return (T) mapper.convertValue(object, toValueTypeRef);
    }

}
