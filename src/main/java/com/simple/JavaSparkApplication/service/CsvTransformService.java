package com.simple.JavaSparkApplication.service;

import com.simple.JavaSparkApplication.io.CsvReader;
import com.simple.JavaSparkApplication.io.CsvWriter;
import org.apache.spark.sql.*;
import org.apache.spark.sql.functions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CsvTransformService {

    private final SparkSession spark;
    private final CsvReader csvReader;
    private final CsvWriter csvWriter;

    @Value("${input.resources.path}")
    private String inputPath;

    public CsvTransformService() {
        System.setProperty("hadoop.home.dir", "E:\\software\\hadoop-3.0.0");
        System.setProperty("hadoop.native.lib", "false");

        this.spark = SparkSession.builder()
                .appName("SpringBoot-Spark-CSV")
                .master("local[*]")
                .config("spark.ui.enabled", "false")
                .config("spark.ui.showConsoleProgress", "false")
                .config("spark.eventLog.enabled", "false")
                .config("spark.hadoop.native.lib", "false")
                .getOrCreate();

        this.csvReader = new CsvReader(spark);
        this.csvWriter = new CsvWriter();
    }

    public String transformCsv() {
        Dataset<Row> df = csvReader.readCsv(inputPath);

        Dataset<Row> transformedDf = df
                .withColumn("NewCol", functions.lit("static_value"))
                .withColumn("Name", functions.concat(functions.col("First Name"),functions.lit(" "), functions.col("Last Name")));

        String outputDir = "E:/Projects/RC-Hackathon/JavaSparkApplication/output";
        csvWriter.writeCsv(transformedDf, outputDir);

        return "CSV transformed successfully. Output written to: " + outputDir + "/output.csv";
    }
}