package com.tanghui.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("student")
public class Student {
    @TableId(type = IdType.AUTO)
    private Integer id;         // 学生ID
    private String name;        // 学生姓名
    private LocalDateTime createTime; // 创建时间

    // 关联成绩（非数据库字段）
    private List<Score> scores;
}