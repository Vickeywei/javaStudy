package com.interview.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.common.result.Result;
import com.interview.entity.Submission;
import com.interview.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    @PostMapping
    public Result<Long> submit(@RequestBody Map<String, Object> params) {
        Long id = submissionService.submit(
            ((Number) params.get("userId")).longValue(),
            ((Number) params.get("questionId")).longValue(),
            (String) params.get("code"),
            ((Number) params.get("language")).intValue()
        );
        return Result.success(id);
    }

    @GetMapping("/user/{userId}")
    public Result<Page<Submission>> listByUser(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(submissionService.listByUser(userId, page, size));
    }

    @PutMapping("/{id}/result")
    public Result<Void> updateResult(
            @PathVariable Long id,
            @RequestBody Map<String, Object> result) {
        submissionService.updateResult(
            id,
            ((Number) result.get("status")).intValue(),
            (String) result.get("result"),
            ((Number) result.get("score")).doubleValue()
        );
        return Result.success(null);
    }
}
