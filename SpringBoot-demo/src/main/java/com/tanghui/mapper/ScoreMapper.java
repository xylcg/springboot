package com.tanghui.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tanghui.entity.Score;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ScoreMapper extends BaseMapper<Score> {
    // 根据学生ID查询成绩
    List<Score> selectByStudentId(@Param("studentId") Integer studentId);

    // 删除学生的某门课程成绩
    int deleteByStudentAndCourse(@Param("studentId") Integer studentId, @Param("courseId") Integer courseId);
}