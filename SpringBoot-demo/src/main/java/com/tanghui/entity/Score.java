package com.tanghui.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("score")
public class Score {
    @TableId(type = IdType.AUTO)
    private Integer id;         // 成绩ID
    private Integer studentId;  // 学生ID
    private Integer courseId;   // 课程ID
    private Double score;       // 分数
    private LocalDateTime createTime; // 创建时间

    // 关联课程名称（非数据库字段）
    private String courseName;
}