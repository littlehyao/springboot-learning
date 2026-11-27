## springboot-mybatis

*本模块主要演示 Spring Boot 框架集成 MyBatis 的使用示例，顺带演示数据库连接池 Druid 的配置和使用。*

---

### 快速入门

- 引入 MyBatis 依赖: `mybatis-spring-boot-starter`, 引入数据库连接池依赖: `druid-spring-boot-starter`。
- 在 application 文件中配置 MyBatis。
- 创建 mapper 接口，添加 `@Mapper` 注解，定义接口方法。 
- 同样的，可以用注解定义 SQL，也可以用 XML 文件定义 SQL。
- 在要使用的地方注入 mapper 接口使用即可。

### 知识汇总

我们先来回顾一下 Mybatis 的基本用法，参考[Mybatis 官方文档](https://mybatis.org/mybatis-3/zh_CN/index.html)。

首先是配置文件：

1. 创建 `mybatis-config.xml` 配置文件

2. 在 `mybatis-config.xml` 的 `<mappers>` 中添加 mapper 文件

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE configuration PUBLIC "-//mybatis.org//DTD Config 3.0//EN"
"http://mybatis.org/dtd/mybatis-3-config.dtd">
<configuration>
    <environments default="development">
        <environment>
            <transactionManager type="JDBC"/>
            <dataSource type="POOLED">
                <property name="driver" value="com.mysql.jdbc.Driver"/>
                <property name="url" value="jdbc:mysql://localhost:3306/hyao_learning?useSSL=true&amp;serverTimezone=Asia/Shanghai&amp;useUnicode=true&amp;characterEncoding=utf-8"/>
                <property name="username" value="root"/>
                <property name="password" value="123456"/>
            </dataSource>
        </environment>
    </environments>
    <mappers>
        <mapper class="com.hyao.learning.mybatis.mapper.UserInfoMapper"/>
    </mappers>
</configuration>
```

然后是代码中：

3. mapper 接口或 xml 编写

4. 创建配置文件对应的 SqlSessionFactory

5. 通过 SqlSessionFactory 获取 SqlSession

6. SqlSession 获取 Mapper 接口的实例
   
7. 调用 Mapper 方法执行数据库操作
   
8. 提交事务并关闭 SqlSession

```java
public interface UserInfoMapper {
    @Select("SELECT * FROM user_info WHERE id = #{id}")
    UserInfo selectUserInfoById(Long id);
}
```

```java
public class MybatisTest {
    
    private static final String MYBATIS_CONFIG = "mybatis-config.xml";

    public static void main() {
        SqlSessionFactory sqlSessionFactory = getSqlSessionFactory(MYBATIS_CONFIG);
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            UserInfoMapper userInfoMapper = sqlSession.getMapper(UserInfoMapper.class);
            UserInfo userInfo = userInfoMapper.selectUserInfoById(1L);
            // ...
        }
    }

    private static SqlSessionFactory getSqlSessionFactory(String resource) {
        try (InputStream in = Resources.getResourceAsStream(resource)) {
            return new SqlSessionFactoryBuilder().build(in);
        }
    }
}
```

集成到 Spring Boot 之后，依托 Spring 强大的 IoC 和 AOP 功能，以及 Spring Boot 的自动配置，MyBatis 的使用变得更加简单和方便。
只需要三步即可：
1. 引入 starter 依赖

2. 配置 properties

3. 使用
