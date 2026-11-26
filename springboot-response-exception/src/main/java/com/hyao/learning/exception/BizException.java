package com.hyao.learning.exception;

import lombok.Getter;
import org.slf4j.helpers.MessageFormatter;

/**
 * 业务异常。
 */
@Getter
public class BizException extends RuntimeException {
    private final String code;
    private final String message;

    public BizException(IErrorCode errorCode, String... args) {
        this.code = errorCode.getCode();
        this.message = MessageFormatter.format(errorCode.getMessage(), args).getMessage();
    }
}
