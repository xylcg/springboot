package com.tanghui.service;

import com.tanghui.entity.SysUser;

public interface SysUserService {
    // 登录验证
    SysUser login(String username, String password);

    // 注册用户
    boolean register(String username, String password);

    // 检查用户名是否存在
    boolean existsUsername(String username);
}