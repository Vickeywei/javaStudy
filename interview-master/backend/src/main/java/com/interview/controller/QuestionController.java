package com.interview.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.entity.Question;
import com.interview.entity.QuestionOption;
import com.interview.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.interview.common.result.Result;
import java.util.Map;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    
    @Autowired
    private QuestionService questionService;
    
    @GetMapping
    public Result<Page<Question>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Integer difficulty) {
        return Result.success(questionService.listPage(page, size, status, difficulty));
    }
    
    @GetMapping("/{id}")
    public Result<Map<String, Object>> getById(@PathVariable Long id) {
        Question q = questionService.getById(id);
        List<QuestionOption> options = questionService.getOptions(id);
        return Result.success(Map.of("question", q, "options", options));
    }
    
    @PostMapping
    public Result<Long> create(@RequestBody Question question) {
        Long id = questionService.create(question);
        return Result.success(id);
    }
    
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Question question) {
        questionService.update(id, question);
        return Result.success(null);
    }
    
    @PutMapping("/{id}/review")
    public Result<Void> review(@PathVariable Long id, @RequestParam Integer status) {
        questionService.review(id, status);
        return Result.success(null);
    }
}
