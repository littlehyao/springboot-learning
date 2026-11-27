package com.hyao.learning.mybatis.mapper;

import com.hyao.learning.mybatis.entity.UserInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserInfoMapper {

    UserInfo queryUserByUsername(String username);

}
