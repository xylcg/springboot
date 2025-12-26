package com.tanghui.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tanghui.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {
    // 查询学生及关联成绩
    Student selectStudentWithScores(@Param("id") Integer id);

    // 模糊查询学生
    List<Student> selectByKeyword(@Param("keyword") String keyword);
}