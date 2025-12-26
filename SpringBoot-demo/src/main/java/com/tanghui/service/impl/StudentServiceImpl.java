package com.tanghui.service.impl;

import com.tanghui.entity.Student;
import com.tanghui.mapper.StudentMapper;
import com.tanghui.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentMapper studentMapper;

    @Override
    public List<Student> listAll() {
        return studentMapper.selectList(null);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.selectStudentWithScores(id);
    }

    @Override
    public boolean save(Student student) {
        return studentMapper.insert(student) > 0;
    }

    @Override
    public boolean update(Student student) {
        return studentMapper.updateById(student) > 0;
    }

    @Override
    public boolean remove(Integer id) {
        return studentMapper.deleteById(id) > 0;
    }

    @Override
    public List<Student> listByKeyword(String keyword) {
        return studentMapper.selectByKeyword(keyword);
    }
}