package com.hyao.learning.autoconfig;

import com.hyao.learning.exception.GlobalExceptionHandler;
import com.hyao.learning.response.ResponseWrapperAdvice;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.jackson.autoconfigure.JacksonAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

@AutoConfiguration(after = JacksonAutoConfiguration.class)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnClass({ResponseWrapperAdvice.class, JacksonJsonHttpMessageConverter.class, ObjectMapper.class})
public class WebAutoConfiguration {
    /**
     * 统一响应包装：需要用到 Spring Boot 自动配置的那个 ObjectMapper，所以本配置类排在 JacksonAutoConfiguration 之后。
     */
    @Bean
    @ConditionalOnMissingBean
    public ResponseWrapperAdvice responseWrapperAdvice(JsonMapper jsonMapper) {
        return new ResponseWrapperAdvice(jsonMapper);
    }

    /**
     * 全局异常处理：业务异常返回 200 + 业务码，请求/参数异常保留原始 HTTP 状态码，响应体同样是 Result
     */
    @Bean
    @ConditionalOnMissingBean
    public GlobalExceptionHandler globalExceptionHandler() {
        return new GlobalExceptionHandler();
    }

}
