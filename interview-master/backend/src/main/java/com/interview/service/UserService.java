package com.interview.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.entity.User;

public interface UserService {
    User register(String username, String password, String email);
    String login(String username, String password);
    User getCurrentUser(Long userId);
    Page<User> listPage(int page, int size, String keyword);
    void updateStatus(Long id, Integer status);
}
