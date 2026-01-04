package org.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.admin.dao.mapper")
public class shortLinkAdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(shortLinkAdminApplication.class, args);
    }
}
