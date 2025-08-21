package com.simple.JavaSparkApplication;

import com.simple.JavaSparkApplication.service.CsvTransformService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaSparkApplication implements CommandLineRunner {

	@Autowired
	private CsvTransformService csvTransformService;
	private static final Logger log = LoggerFactory.getLogger(JavaSparkApplication.class);


	public static void main(String[] args) {
		SpringApplication.run(JavaSparkApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("Starting the CSV TRANSFORMER SERVICE APPLICATION");
		String result = csvTransformService.transformCsv();
		log.info(result);
	}
}
