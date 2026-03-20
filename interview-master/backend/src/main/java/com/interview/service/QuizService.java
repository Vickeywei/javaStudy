package com.interview.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.interview.entity.QuizRecord;

public interface QuizService extends IService<QuizRecord> {
    QuizRecord submitAnswer(Long userId, Long questionId, String answer, String code);
    Page<QuizRecord> getRecords(Long userId, Integer page, Integer size);
    Object getStatistics(Long userId);
}
