package com.nkadev.taskm.controller;

import com.nkadev.taskm.entity.Task;
import com.nkadev.taskm.service.CSVexport;
import com.nkadev.taskm.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/task")
public class TaskController {

    @Autowired
    TaskService taskService;

    @Autowired
    private CSVexport csVexport;

    @GetMapping("alltask")
    public ResponseEntity<List<Task>> getAllTasks(){
        return taskService.getAllTasks();
    }
    @GetMapping("id/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id);
    }

    @RequestMapping("search/{search}")
    public ResponseEntity<List<Task>> getTaskBySearch(@PathVariable String search){
        return taskService.getTaskBySearch(search);
    }
    @GetMapping("taskStatus/{taskStatus}")
    public ResponseEntity<List<Task>> getTaskByTaskStatus(@PathVariable Task.TaskStatus taskStatus){
        return taskService.getTaskByTaskStatus(taskStatus);
}

    @GetMapping("createdAt/{createdAt}")
    public ResponseEntity<List<Task>> getTaskByCreatedAt(@PathVariable java.time.Instant createdAt){
        return taskService.getTaskByCreatedAt(createdAt);
    }

    @PostMapping("create")
    public ResponseEntity<String> createTask(@RequestBody Task task){
        return taskService.createTask(task);
    }
    @DeleteMapping("delete")
    public ResponseEntity<String> deleteTask(@RequestParam Long id){
        return taskService.deleteTask(id);
    }

    @PutMapping("update")
    public ResponseEntity<String> updateTask(@RequestBody Task task){
        return taskService.updateTask(task);
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportTasks() {

        List<Task> tasks = taskService.getAllTasks().getBody();
        byte[] csvData = csVexport.exportTasksToCsv(tasks);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=tasks.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csvData);
    }
}
