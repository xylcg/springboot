package com.tanghui.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@Aspect
@Component
public class LogAspect {
    // 切入点：所有Service方法
    @Pointcut("execution(* com.tanghui.service.impl.*.*(..))")
    public void servicePointcut() {}

    // 后置返回通知：记录操作日志
    @AfterReturning("servicePointcut()")
    public void logAfterReturning(JoinPoint joinPoint) {
        // 操作时间
        String operateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        // 操作位置（类名.方法名）
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String operateLocation = className + "." + methodName;
        // 操作描述
        String operateDesc = getOperateDesc(className, methodName);

        // 输出日志
        log.info("【数据库操作日志】 时间：{} | 位置：{} | 描述：{}",
                operateTime, operateLocation, operateDesc);
    }

    // 自定义操作描述
    private String getOperateDesc(String className, String methodName) {
        if (className.contains("SysUser")) {
            if (methodName.equals("login")) return "用户登录验证";
            if (methodName.equals("register")) return "新增系统用户";
            if (methodName.equals("existsUsername")) return "检查用户名是否存在";
        } else if (className.contains("Student")) {
            if (methodName.equals("listAll")) return "查询所有学生信息";
            if (methodName.equals("getById")) return "查询指定学生信息";
            if (methodName.equals("save")) return "新增学生信息";
            if (methodName.equals("update")) return "修改学生信息";
            if (methodName.equals("remove")) return "删除学生信息";
        } else if (className.contains("Course")) {
            if (methodName.equals("listAll")) return "查询所有课程信息";
            if (methodName.equals("getById")) return "查询指定课程信息";
            if (methodName.equals("save")) return "新增课程信息";
            if (methodName.equals("update")) return "修改课程信息";
            if (methodName.equals("remove")) return "删除课程信息";
        } else if (className.contains("Score")) {
            if (methodName.equals("listByStudentId")) return "查询学生成绩";
            if (methodName.equals("save")) return "新增学生成绩";
            if (methodName.equals("update")) return "修改学生成绩";
            if (methodName.equals("remove")) return "删除学生成绩";
        }
        return "执行数据库操作";
    }
}