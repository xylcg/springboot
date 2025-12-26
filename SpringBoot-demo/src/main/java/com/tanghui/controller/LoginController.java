package com.tanghui.controller;

import com.tanghui.entity.SysUser;
import com.tanghui.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

@Controller
@RequiredArgsConstructor
public class LoginController {
    private final SysUserService sysUserService;

    // 登录页
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // 登录提交
    @PostMapping("/doLogin")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {
        SysUser user = sysUserService.login(username, password);
        if (user != null) {
            session.setAttribute("loginUser", user);
            return "redirect:/index"; // 登录成功跳首页
        } else {
            if (!sysUserService.existsUsername(username)) {
                model.addAttribute("error", "用户不存在，请先注册");
                return "register"; // 用户不存在跳注册页
            } else {
                model.addAttribute("error", "密码错误");
                model.addAttribute("username", username);
                return "login"; // 密码错误返回登录页
            }
        }
    }

    // 注册页
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // 注册提交
    @PostMapping("/doRegister")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           Model model) {
        if (sysUserService.existsUsername(username)) {
            model.addAttribute("error", "用户名已存在");
            return "register";
        }
        boolean success = sysUserService.register(username, password);
        if (success) {
            model.addAttribute("msg", "注册成功，请登录");
            return "login";
        } else {
            model.addAttribute("error", "注册失败，请重试");
            return "register";
        }
    }

    // 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // 首页
    @GetMapping("/index")
    public String index(HttpSession session, Model model) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("username", user.getUsername());
        return "index";
    }
}