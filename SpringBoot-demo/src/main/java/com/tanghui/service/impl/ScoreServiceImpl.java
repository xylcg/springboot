package com.tanghui.service.impl;

import com.tanghui.entity.Score;
import com.tanghui.mapper.ScoreMapper;
import com.tanghui.service.ScoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScoreServiceImpl implements ScoreService {
    private final ScoreMapper scoreMapper;

    @Override
    public List<Score> listByStudentId(Integer studentId) {
        return scoreMapper.selectByStudentId(studentId);
    }

    @Override
    public boolean save(Score score) {
        return scoreMapper.insert(score) > 0;
    }

    @Override
    public boolean update(Score score) {
        return scoreMapper.updateById(score) > 0;
    }

    @Override
    public boolean remove(Integer id) {
        return scoreMapper.deleteById(id) > 0;
    }

    @Override
    public boolean removeByStudentAndCourse(Integer studentId, Integer courseId) {
        return scoreMapper.deleteByStudentAndCourse(studentId, courseId) > 0;
    }
}