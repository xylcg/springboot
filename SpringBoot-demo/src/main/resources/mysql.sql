-- 1. 创建并使用数据库
CREATE DATABASE IF NOT EXISTS ssm_integrate_db;
USE ssm_integrate_db;

-- 2. 创建用户表
CREATE TABLE IF NOT EXISTS sys_user (
                                        id INT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
                                        username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
    ) COMMENT '系统用户表';

-- 3. 创建学生表
CREATE TABLE IF NOT EXISTS student (
                                       id INT PRIMARY KEY AUTO_INCREMENT COMMENT '学生ID',
                                       name VARCHAR(50) NOT NULL COMMENT '学生姓名',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
    ) COMMENT '学生信息表';

-- 4. 创建课程表
CREATE TABLE IF NOT EXISTS course (
                                      id INT PRIMARY KEY AUTO_INCREMENT COMMENT '课程ID',
                                      name VARCHAR(100) NOT NULL COMMENT '课程名称',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
    ) COMMENT '课程信息表';

-- 5. 创建成绩表
CREATE TABLE IF NOT EXISTS score (
                                     id INT PRIMARY KEY AUTO_INCREMENT COMMENT '成绩ID',
                                     student_id INT NOT NULL COMMENT '关联学生ID',
                                     course_id INT NOT NULL COMMENT '关联课程ID',
                                     score DECIMAL(5,1) NOT NULL COMMENT '分数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES course(id) ON DELETE CASCADE,
    UNIQUE KEY uk_student_course (student_id, course_id) COMMENT '学生+课程唯一约束'
    ) COMMENT '学生成绩表';

-- 6. 插入用户数据（密码：123456）
INSERT INTO sys_user (username, password) VALUES ('admin', '123456');
INSERT INTO sys_user (username, password) VALUES ('tanghui', '654321');
INSERT INTO sys_user (username, password) VALUES ('zhangsan', '111111');

-- 7. 插入学生数据
INSERT INTO student (name) VALUES ('唐辉');
INSERT INTO student (name) VALUES ('张三');
INSERT INTO student (name) VALUES ('李四');

-- 8. 插入课程数据
INSERT INTO course (name) VALUES ('Java Web框架技术');
INSERT INTO course (name) VALUES ('MySQL数据库');
INSERT INTO course (name) VALUES ('数据结构');
INSERT INTO course (name) VALUES ('计算机网络');

-- 9. 插入成绩数据
INSERT INTO score (student_id, course_id, score) VALUES (1, 1, 96.5);
INSERT INTO score (student_id, course_id, score) VALUES (1, 2, 92.0);
INSERT INTO score (student_id, course_id, score) VALUES (1, 3, 89.5);
INSERT INTO score (student_id, course_id, score) VALUES (2, 1, 88.0);
INSERT INTO score (student_id, course_id, score) VALUES (2, 4, 90.5);
INSERT INTO score (student_id, course_id, score) VALUES (3, 1, 93.0);
INSERT INTO score (student_id, course_id, score) VALUES (3, 2, 87.5);