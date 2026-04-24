package com.nkadev.taskm.service;
import com.nkadev.taskm.entity.Task;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.tomcat.util.http.fileupload.ByteArrayOutputStream;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class CSVexport {

    public byte[] exportTasksToCsv(List<Task> tasks) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             CSVPrinter csvPrinter = new CSVPrinter(
                     new OutputStreamWriter(out, StandardCharsets.UTF_8),
                     CSVFormat.DEFAULT.withHeader(
                             "id", "taskTitle", "taskStatus",
                             "taskDescription", "createdAt",
                             "updatedAt", "endTime", "beginTime"
                     )
             )) {

            for (Task task : tasks) {
                csvPrinter.printRecord(
                        task.getId(),
                        task.getTaskTitle(),
                        task.getTaskStatus() != null ? task.getTaskStatus().name() : "",
                        task.getTaskDescription(),
                        task.getCreatedAt() != null ? task.getCreatedAt().toString() : "",
                        task.getUpdatedAt() != null ? task.getUpdatedAt().toString() : "",
                        task.getEndTime() != null ? task.getEndTime().toString() : "",
                        task.getBeginTime() != null ? task.getBeginTime().toString() : ""
                );            }

            csvPrinter.flush();
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Failed to export CSV", e);
        }
    }
}