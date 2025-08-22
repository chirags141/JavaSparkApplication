package com.simple.JavaSparkApplication;

import com.simple.JavaSparkApplication.service.CsvTransformService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ApplicationRunner implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(JavaSparkApplication.class);

    @Autowired
    private CsvTransformService transformService;



    @Override
    public void run(String... args) {
        log.info("ApplicationRunner started...");

        // Example call to trigger the CSV transformation
        // You can replace input/output with actual file paths or args[0], args[1]
        transformService.transformCsv();

        log.info("ApplicationRunner finished.");
    }
}