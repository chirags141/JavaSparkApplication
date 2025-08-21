package com.simple.JavaSparkApplication.io;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;

public class CsvReader {

    private final SparkSession spark;

    public CsvReader(SparkSession spark) {
        this.spark = spark;
    }

    public Dataset<Row> readCsv(String resourcePath) {
        try {
            URL resource = getClass().getClassLoader().getResource(resourcePath);
            if (resource == null) {
                throw new IllegalArgumentException("File not found: " + resourcePath);
            }
            File file = new File(resource.toURI());

            return spark.read()
                    .option("header", "true")
                    .option("inferSchema", "true")
                    .csv(file.getAbsolutePath());

        } catch (URISyntaxException e) {
            throw new RuntimeException("Invalid resource path: " + resourcePath, e);
        }
    }
}
