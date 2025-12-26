package com.tanghui.controller;

import com.tanghui.entity.Student;
import com.tanghui.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    // 学生列表页
    @GetMapping("/list")
    public String list(Model model, @RequestParam(required = false) String keyword) {
        List<Student> students;
        if (keyword != null && !keyword.isEmpty()) {
            students = studentService.listByKeyword(keyword);
        } else {
            students = studentService.listAll();
        }
        model.addAttribute("students", students);
        model.addAttribute("keyword", keyword);
        return "student/list";
    }

    // 新增学生页
    @GetMapping("/add")
    public String addPage() {
        return "student/add";
    }

    // 新增学生提交
    @PostMapping("/save")
    public String save(Student student) {
        studentService.save(student);
        return "redirect:/student/list";
    }

    // 修改学生页
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Student student = studentService.getById(id);
        model.addAttribute("student", student);
        return "student/edit";
    }

    // 修改学生提交
    @PostMapping("/update")
    public String update(Student student) {
        studentService.update(student);
        return "redirect:/student/list";
    }

    // 删除学生
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        studentService.remove(id);
        return "redirect:/student/list";
    }

    // 学生详情页（含成绩）
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        Student student = studentService.getById(id);
        model.addAttribute("student", student);
        return "student/detail";
    }
}