package com.ganesh.RedisImplMain;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication(
        scanBasePackages = {"com.ganesh.RedisImplMain", "com/ganesh/RedisImplMain/config", "com/ganesh/RedisImplMain/controller", "com/ganesh/RedisImplMain/entity", "com/ganesh/RedisImplMain/repository", "com/ganesh/RedisImplMain/service"}
)
@EnableCaching
public class RedisImplMainApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisImplMainApplication.class, args);
	}

}
