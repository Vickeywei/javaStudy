package com.interview.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.common.result.Result;
import com.interview.entity.QuizRecord;
import com.interview.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/submit")
    public Result<QuizRecord> submit(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody SubmitRequest request) {
        Long userId = extractUserId(token);
        QuizRecord record = quizService.submitAnswer(userId, request.getQuestionId(),
                request.getAnswer(), request.getCode());
        return Result.success(record);
    }

    @GetMapping("/records")
    public Result<Page<QuizRecord>> getRecords(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Long userId = extractUserId(token);
        return Result.success(quizService.getRecords(userId, page, size));
    }

    @GetMapping("/statistics")
    public Result<Object> getStatistics(
            @RequestHeader(value = "Authorization", required = false) String token) {
        Long userId = extractUserId(token);
        return Result.success(quizService.getStatistics(userId));
    }

    private Long extractUserId(String token) {
        if (token == null || token.isEmpty()) return 1L;
        try {
            String[] parts = token.split("_");
            return Long.parseLong(parts[1]);
        } catch (Exception e) {
            return 1L;
        }
    }

    public static class SubmitRequest {
        private Long questionId;
        private String answer;
        private String code;
        public Long getQuestionId() { return questionId; }
        public void setQuestionId(Long questionId) { this.questionId = questionId; }
        public String getAnswer() { return answer; }
        public void setAnswer(String answer) { this.answer = answer; }
        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }
    }
}
