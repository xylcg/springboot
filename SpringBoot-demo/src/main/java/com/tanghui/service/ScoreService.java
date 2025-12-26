package com.tanghui.service;

import com.tanghui.entity.Score;

import java.util.List;

public interface ScoreService {
    // 根据学生ID查询成绩
    List<Score> listByStudentId(Integer studentId);

    // 新增成绩
    boolean save(Score score);

    // 修改成绩
    boolean update(Score score);

    // 删除成绩
    boolean remove(Integer id);

    // 删除学生的某门课程成绩
    boolean removeByStudentAndCourse(Integer studentId, Integer courseId);
}