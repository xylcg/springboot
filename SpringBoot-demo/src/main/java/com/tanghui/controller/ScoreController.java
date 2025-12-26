package com.tanghui.controller;

import com.tanghui.entity.Score;
import com.tanghui.service.CourseService;
import com.tanghui.service.ScoreService;
import com.tanghui.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/score")
@RequiredArgsConstructor
public class ScoreController {
    private final ScoreService scoreService;
    private final StudentService studentService;
    private final CourseService courseService;

    // 新增成绩页
    @GetMapping("/add/{studentId}")
    public String addPage(@PathVariable Integer studentId, Model model) {
        model.addAttribute("studentId", studentId);
        model.addAttribute("courses", courseService.listAll());
        return "score/add";
    }

    // 新增成绩提交
    @PostMapping("/save")
    public String save(Score score) {
        scoreService.save(score);
        return "redirect:/student/detail/" + score.getStudentId();
    }

    // 修改成绩页
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Score score = scoreService.getById(id);
        model.addAttribute("score", score);
        model.addAttribute("courses", courseService.listAll());
        return "score/edit";
    }

    // 修改成绩提交
    @PostMapping("/update")
    public String update(Score score) {
        scoreService.update(score);
        return "redirect:/student/detail/" + score.getStudentId();
    }

    // 删除成绩
    @GetMapping("/delete/{id}/{studentId}")
    public String delete(@PathVariable Integer id, @PathVariable Integer studentId) {
        scoreService.remove(id);
        return "redirect:/student/detail/" + studentId;
    }
}