package com.tanghui.service.impl;

import com.tanghui.entity.SysUser;
import com.tanghui.mapper.SysUserMapper;
import com.tanghui.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SysUserServiceImpl implements SysUserService {
    private final SysUserMapper sysUserMapper;

    @Override
    public SysUser login(String username, String password) {
        SysUser user = sysUserMapper.selectByUsername(username);
        if (user != null && password.equals(user.getPassword())) {
            return user;
        }
        return null;
    }

    @Override
    public boolean register(String username, String password) {
        if (existsUsername(username)) {
            return false;
        }
        SysUser user = new SysUser();
        user.setUsername(username);
        user.setPassword(password);
        return sysUserMapper.insert(user) > 0;
    }

    @Override
    public boolean existsUsername(String username) {
        return sysUserMapper.selectByUsername(username) != null;
    }
}