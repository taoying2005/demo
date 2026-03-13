package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== supplier表结构 ===");
        System.out.println("字段名 | 数据类型 | 默认值 | 是否可空");
        System.out.println("------------------------------------");
        
        jdbcTemplate.query(
            "SELECT column_name, data_type, column_default, is_nullable FROM information_schema.columns WHERE table_name = 'supplier' ORDER BY ordinal_position",
            (rs, rowNum) -> {
                String columnName = rs.getString("column_name");
                String dataType = rs.getString("data_type");
                String columnDefault = rs.getString("column_default");
                String isNullable = rs.getString("is_nullable");
                
                System.out.printf("%s | %s | %s | %s\n", columnName, dataType, columnDefault, isNullable);
                return null;
            }
        );
        
        System.out.println("=== 表结构查询完成 ===");
    }

}
