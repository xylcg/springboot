package com.tanghui.service;

import com.tanghui.entity.Course;

import java.util.List;

public interface CourseService {
    // 查询所有课程
    List<Course> listAll();

    // 根据ID查询课程
    Course getById(Integer id);

    // 新增课程
    boolean save(Course course);

    // 修改课程
    boolean update(Course course);

    // 删除课程
    boolean remove(Integer id);
}