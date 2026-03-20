package com.interview.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.interview.entity.Submission;
import com.interview.mapper.SubmissionMapper;
import com.interview.service.SubmissionService;
import org.springframework.stereotype.Service;

@Service
public class SubmissionServiceImpl extends ServiceImpl<SubmissionMapper, Submission> implements SubmissionService {

    @Override
    public Long submit(Long userId, Long questionId, String code, Integer language) {
        Submission submission = new Submission();
        submission.setUserId(userId);
        submission.setQuestionId(questionId);
        submission.setCode(code);
        submission.setLanguage(language);
        submission.setStatus(1);
        this.save(submission);
        return submission.getId();
    }

    @Override
    public Page<Submission> listByUser(Long userId, int page, int size) {
        Page<Submission> p = new Page<>(page, size);
        LambdaQueryWrapper<Submission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Submission::getUserId, userId).orderByDesc(Submission::getCreatedAt);
        return this.page(p, wrapper);
    }

    @Override
    public void updateResult(Long id, Integer status, String result, Double score) {
        this.lambdaUpdate().eq(Submission::getId, id)
                .set(Submission::getStatus, status)
                .set(Submission::getResult, result)
                .set(Submission::getScore, score)
                .update();
    }
}
