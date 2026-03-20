package com.interview.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.entity.Submission;

public interface SubmissionService {
    Long submit(Long userId, Long questionId, String code, Integer language);
    Page<Submission> listByUser(Long userId, int page, int size);
    void updateResult(Long id, Integer status, String result, Double score);
}
