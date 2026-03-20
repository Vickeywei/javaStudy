package com.interview.controller;

import com.interview.entity.User;
import com.interview.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import com.interview.common.result.Result;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @GetMapping("/me")
    public Result<User> getCurrentUser(@RequestHeader(value = "X-User-Id", required = false) Long userId) {
        if (userId == null) return Result.error("未登录");
        return Result.success(authService.getCurrentUser(userId));
    }
}
