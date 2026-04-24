package com.nkadev.taskm;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.nkadev.taskm.dao")

public class taskmappApplication {

	public static void main(String[] args) {
		SpringApplication.run(taskmappApplication.class, args);
	}

}
