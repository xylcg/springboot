package com.tanghui.service.impl;

import com.tanghui.entity.Course;
import com.tanghui.mapper.CourseMapper;
import com.tanghui.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseMapper courseMapper;

    @Override
    public List<Course> listAll() {
        return courseMapper.selectList(null);
    }

    @Override
    public Course getById(Integer id) {
        return courseMapper.selectById(id);
    }

    @Override
    public boolean save(Course course) {
        return courseMapper.insert(course) > 0;
    }

    @Override
    public boolean update(Course course) {
        return courseMapper.updateById(course) > 0;
    }

    @Override
    public boolean remove(Integer id) {
        return courseMapper.deleteById(id) > 0;
    }
}