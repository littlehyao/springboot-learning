package com.hyao.learning.mybatis.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户信息实体类。
 */
@Data
public class UserInfo {
    private Long id;

    private String username;

    private String email;

    private Integer status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
