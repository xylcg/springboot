package com.tanghui.service;

import com.tanghui.entity.Student;

import java.util.List;

public interface StudentService {
    // 查询所有学生
    List<Student> listAll();

    // 根据ID查询学生（含成绩）
    Student getById(Integer id);

    // 新增学生
    boolean save(Student student);

    // 修改学生
    boolean update(Student student);

    // 删除学生
    boolean remove(Integer id);

    // 模糊查询学生
    List<Student> listByKeyword(String keyword);
}