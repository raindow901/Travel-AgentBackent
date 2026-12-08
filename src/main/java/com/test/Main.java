package com.test;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;

import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        // 获取当前工作目录（通常是项目根目录），作为代码生成的基准路径
        String projectPath = System.getProperty("user.dir");

        // 创建代码生成器并配置数据库连接（数据库 URL、用户名、密码）
        FastAutoGenerator.create(
                        "jdbc:mysql://localhost:3306/travel_agent?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true",
                        "root",
                        "")
                // 全局配置
                .globalConfig(builder -> {
                    builder.author("wjc")                    // 生成代码的 @author 注释作者
                            .disableOpenDir()                // 生成完成后不自动打开输出目录
                            .outputDir(projectPath + "/src/main/java") // 代码输出目录
                            .fileOverride();                 // 已存在同名文件时直接覆盖
                })
                // 包配置
                .packageConfig(builder -> {
                    builder.parent("com.test")               // 基础包名
                            .entity("entity")                // 实体类包：com.test.entity
                            .mapper("mapper")                // Mapper 接口包：com.test.mapper
                            .service("service")              // Service 接口包：com.test.service
                            .serviceImpl("service.impl")     // Service 实现类包：com.test.service.impl
                            .controller("controller")        // Controller 包：com.test.controller
                            // XML 映射文件单独输出到 resources/mapper 目录
                            .pathInfo(Collections.singletonMap(OutputFile.xml,
                                    projectPath + "/src/main/resources/mapper"));
                })
                // 策略配置
                .strategyConfig(builder -> {
                    builder.addInclude("user", "ai_recommendations") // 只生成这两张表对应的代码
                            .entityBuilder()                    // 实体类生成策略
                            .enableLombok()                     // 使用 Lombok 注解（@Data 等）
                            .naming(NamingStrategy.underline_to_camel)      // 表名下划线转驼峰
                            .columnNaming(NamingStrategy.underline_to_camel) // 字段名下划线转驼峰
                            .mapperBuilder()                    // Mapper 生成策略
                            .enableBaseResultMap()              // 生成 BaseResultMap
                            .enableBaseColumnList()             // 生成 BaseColumnList
                            .serviceBuilder()                   // Service 生成策略
                            .formatServiceFileName("%sService")         // 接口命名：XxxService
                            .formatServiceImplFileName("%sServiceImpl")  // 实现类命名：XxxServiceImpl
                            .controllerBuilder()                // Controller 生成策略
                            .enableRestStyle();                 // 生成 @RestController 风格
                })
                // 执行生成
                .execute();

        System.out.println("代码生成成功！");
        System.out.println("输出目录：" + projectPath + "/src/main/java");
    }
}