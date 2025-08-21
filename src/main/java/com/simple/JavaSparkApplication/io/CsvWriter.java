package com.simple.JavaSparkApplication.io;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SaveMode;

import java.io.IOException;
import java.nio.file.*;

public class CsvWriter {

    public void writeCsv(Dataset<Row> dataset, String outputDir) {
        // Write as single file (inside a folder)
        dataset.coalesce(1)
                .write()
                .option("header", "true")
                .mode(SaveMode.Overwrite)
                .csv(outputDir);

        try {
            Path dir = Paths.get(outputDir);
            Path partFile = Files.list(dir)
                    .filter(path -> path.getFileName().toString().startsWith("part-"))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("No part file found"));

            Path outputFile = dir.resolve("output.csv");

            if (Files.exists(outputFile)) {
                Files.delete(outputFile);
            }

            Files.move(partFile, outputFile, StandardCopyOption.REPLACE_EXISTING);

            // Clean up Spark metadata files
            Files.list(dir)
                    .filter(path -> !path.getFileName().toString().equals("output.csv"))
                    .forEach(path -> {
                        try { Files.delete(path); } catch (IOException ignored) {}
                    });

        } catch (IOException e) {
            throw new RuntimeException("Failed to rename part file", e);
        }
    }
}
