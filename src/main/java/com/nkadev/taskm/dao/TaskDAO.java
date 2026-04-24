package com.nkadev.taskm.dao;

import com.nkadev.taskm.entity.Task;
import org.apache.ibatis.annotations.Mapper;

import java.time.Instant;
import java.util.List;

@Mapper
public interface TaskDAO{
    Task findByIdAndUsername(Long id, String username);

    List<Task> findAllByTaskStatusAndUsername(Task.TaskStatus taskStatus, String username);

    List<Task> findAllByCreatedAt(Instant createdAt, String username);
    List<Task> findAllByUsername(String username);

    void insert(Task task);

    void update(Task task);
    void deleteById(Long id, String username);
    List<Task> findBySearch(String search, String username);


}