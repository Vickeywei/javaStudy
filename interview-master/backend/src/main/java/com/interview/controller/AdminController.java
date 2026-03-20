package com.interview.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.common.result.Result;
import com.interview.entity.Question;
import com.interview.entity.Submission;
import com.interview.entity.User;
import com.interview.mapper.QuestionMapper;
import com.interview.mapper.SubmissionMapper;
import com.interview.mapper.UserMapper;
import com.interview.service.QuestionService;
import com.interview.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private QuestionMapper questionMapper;

    @Autowired
    private SubmissionMapper submissionMapper;

    @GetMapping("/dashboard/summary")
    public Result<Map<String, Long>> getDashboardSummary() {
        Map<String, Long> summary = new HashMap<>();
        summary.put("totalUsers", userMapper.selectCount(null));
        summary.put("totalQuestions", questionMapper.selectCount(null));
        summary.put(
                "pendingQuestions",
                questionMapper.selectCount(new LambdaQueryWrapper<Question>().eq(Question::getStatus, 1))
        );
        summary.put(
                "pendingSubmissions",
                submissionMapper.selectCount(new LambdaQueryWrapper<Submission>().eq(Submission::getStatus, 1))
        );
        return Result.success(summary);
    }

    @GetMapping("/users")
    public Result<Page<User>> listUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {
        return Result.success(userService.listPage(page, size, keyword));
    }

    @PutMapping("/users/{id}/status")
    public Result<Void> updateUserStatus(
            @PathVariable Long id,
            @RequestParam int status) {
        userService.updateStatus(id, status);
        return Result.success(null);
    }

    @GetMapping("/questions")
    public Result<Page<Question>> listQuestions(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Integer difficulty) {
        return Result.success(questionService.listPage(page, size, status, difficulty));
    }

    @PutMapping("/questions/{id}/review")
    public Result<Void> reviewQuestion(
            @PathVariable Long id,
            @RequestParam Integer status) {
        questionService.review(id, status);
        return Result.success(null);
    }
}
