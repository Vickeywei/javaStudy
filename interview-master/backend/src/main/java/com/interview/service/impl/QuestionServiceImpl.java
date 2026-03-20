package com.interview.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.interview.entity.Question;
import com.interview.entity.QuestionOption;
import com.interview.mapper.QuestionMapper;
import com.interview.mapper.QuestionOptionMapper;
import com.interview.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question> implements QuestionService {

    @Autowired
    private QuestionOptionMapper optionMapper;

    @Override
    public Page<Question> listPage(int page, int size, Integer status, Integer difficulty) {
        Page<Question> p = new Page<>(page, size);
        LambdaQueryWrapper<Question> wrapper = new LambdaQueryWrapper<>();
        if (status != null) wrapper.eq(Question::getStatus, status);
        if (difficulty != null) wrapper.eq(Question::getDifficulty, difficulty);
        wrapper.orderByDesc(Question::getCreatedAt);
        return this.page(p, wrapper);
    }

    @Override
    public Question getById(Long id) {
        return super.getById(id);
    }

    @Override
    public List<QuestionOption> getOptions(Long questionId) {
        return optionMapper.selectList(
            new LambdaQueryWrapper<QuestionOption>().eq(QuestionOption::getQuestionId, questionId)
        );
    }

    @Override
    public Long create(Question question) {
        this.save(question);
        return question.getId();
    }

    @Override
    public void update(Long id, Question question) {
        question.setId(id);
        this.updateById(question);
    }

    @Override
    public void review(Long id, Integer status) {
        this.lambdaUpdate().eq(Question::getId, id).set(Question::getStatus, status).update();
    }

    @Override
    public void incrementSubmitCount(Long id) {
        this.lambdaUpdate().eq(Question::getId, id)
                .setSql("submit_count = submit_count + 1").update();
    }
}
