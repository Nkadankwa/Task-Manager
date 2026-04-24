package com.nkadev.taskm.service;

import com.nkadev.taskm.dao.TaskDAO;
import com.nkadev.taskm.entity.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private String getCurrentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getName();
    }
    @Autowired
    TaskDAO taskDAO;

    public ResponseEntity<List<Task>> getAllTasks() {
        try {
            String username = getCurrentUsername();

            return new ResponseEntity<>(
                    taskDAO.findAllByUsername(username),
                    HttpStatus.OK
            );

        } catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }


    public ResponseEntity<Task> getTaskById(Long id) {
        try {
            String username = getCurrentUsername();
            return new ResponseEntity<>(taskDAO.findByIdAndUsername(id,username),HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new Task(), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<List<Task>> getTaskBySearch(String search) {
        try {
            String username = getCurrentUsername();
            return new ResponseEntity<>(taskDAO.findBySearch(search,username),HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<List<Task>> getTaskByTaskStatus(Task.TaskStatus taskStatus) {
        try {
            String username = getCurrentUsername();
            return new ResponseEntity<>(taskDAO.findAllByTaskStatusAndUsername(taskStatus,username),HttpStatus.OK);

        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Task>> getTaskByCreatedAt(java.time.Instant createdAt) {
        try {
            String username = getCurrentUsername();
            return new ResponseEntity<>(taskDAO.findAllByCreatedAt(createdAt,username),HttpStatus.OK);

        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<String> createTask(Task task) {
        try {
            String username = getCurrentUsername();
            task.setUsername(username);
            taskDAO.insert(task);
            return new ResponseEntity<>("Created",HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("", HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<String> deleteTask(Long id) {
        try {
            String username = getCurrentUsername();

            taskDAO.deleteById(id,username);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("", HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<String> updateTask(Task task) {
        try {
            String username = getCurrentUsername();
            task.setUsername(username);
            taskDAO.update(task);
            return new ResponseEntity<>("Updated",HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("", HttpStatus.BAD_REQUEST);

    }
}
