package com.hyao.learning.response;

import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

/**
 * 响应体包装类。
 */
@RestControllerAdvice(basePackages = "com.hyao.learning", annotations = RestController.class)
public class ResponseWrapperAdvice implements ResponseBodyAdvice<Object> {
    private final JsonMapper jsonMapper;

    public ResponseWrapperAdvice(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        Class<?> parameterType = returnType.getParameterType();
        if (ResponseData.class.isAssignableFrom(parameterType)) {
            return false;
        }
        if (ResponseEntity.class.isAssignableFrom(parameterType)) {
            return false;
        }
        if (CharSequence.class.isAssignableFrom(parameterType)) {
            return true;
        }
        return JacksonJsonHttpMessageConverter.class.isAssignableFrom(converterType);
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {
        ResponseData wrapped = ResponseData.success(body);
        if (CharSequence.class.isAssignableFrom(returnType.getParameterType())) {
            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
            try {
                return jsonMapper.writeValueAsString(wrapped);
            } catch (JacksonException e) {
                throw new RuntimeException("响应体序列化包装失败", e);
            }
        }
        return wrapped;
    }
}
