package com.nkadev.taskm.dao;

import com.nkadev.taskm.entity.Task;
import com.nkadev.taskm.entity.Users;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface UserDAO {
    List<Users> findAllByUsername(String username);

    Users findByUsername(String username);

    void insert(Users users);

    void update(Users users);
    void deleteById(Long id);


}
