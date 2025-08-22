package com.simple.JavaSparkApplication;

import com.simple.JavaSparkApplication.service.CsvTransformService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaSparkApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaSparkApplication.class, args);
	}
}
