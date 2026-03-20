package com.interview.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.interview.common.exception.BusinessException;
import com.interview.entity.User;
import com.interview.mapper.UserMapper;
import com.interview.service.UserService;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.util.HexFormat;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User register(String username, String password, String email) {
        if (this.lambdaQuery().eq(User::getUsername, username).one() != null) {
            throw new BusinessException("用户名已存在");
        }
        if (this.lambdaQuery().eq(User::getEmail, email).one() != null) {
            throw new BusinessException("邮箱已被注册");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(md5(password));
        user.setEmail(email);
        user.setRole(1);
        user.setStatus(1);
        user.setTotalScore(0);
        this.save(user);
        return user;
    }

    @Override
    public String login(String username, String password) {
        User user = this.lambdaQuery()
                .eq(User::getUsername, username)
                .or().eq(User::getEmail, username)
                .one();
        if (user == null) throw new BusinessException("用户不存在");
        if (!md5(password).equals(user.getPassword())) throw new BusinessException("密码错误");
        if (user.getStatus() == 2) throw new BusinessException("账号已被禁用");
        return "token_" + user.getId() + "_" + System.currentTimeMillis();
    }

    @Override
    public User getCurrentUser(Long userId) {
        User user = this.getById(userId);
        if (user != null) user.setPassword(null);
        return user;
    }

    @Override
    public Page<User> listPage(int page, int size, String keyword) {
        Page<User> p = new Page<>(page, size);
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(User::getUsername, keyword).or().like(User::getEmail, keyword);
        }
        wrapper.orderByDesc(User::getCreatedAt);
        return this.page(p, wrapper);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        this.lambdaUpdate().eq(User::getId, id).set(User::getStatus, status).update();
    }

    private String md5(String str) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(str.getBytes());
            return HexFormat.of().formatHex(bytes);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
