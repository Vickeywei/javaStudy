package com.interview.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.interview.entity.Question;
import com.interview.entity.QuizRecord;
import com.interview.mapper.QuestionMapper;
import com.interview.mapper.QuizRecordMapper;
import com.interview.service.QuizService;
import com.interview.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class QuizServiceImpl extends ServiceImpl<QuizRecordMapper, QuizRecord> implements QuizService {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private QuestionMapper questionMapper;

    @Override
    public QuizRecord submitAnswer(Long userId, Long questionId, String answer, String code) {
        Question question = questionService.getById(questionId);
        if (question == null) {
            throw new RuntimeException("题目不存在");
        }

        QuizRecord record = new QuizRecord();
        record.setUserId(userId);
        record.setQuestionId(questionId);
        record.setAnswerText(answer);
        record.setCodeText(code);
        record.setSubmitType(1);

        String normalizedAnswer = answer == null ? "" : answer.trim();
        boolean isCorrect = question.getAnswer() != null &&
                           question.getAnswer().equalsIgnoreCase(normalizedAnswer);
        record.setIsCorrect(isCorrect ? 1 : 2);

        BigDecimal scoreVal = BigDecimal.ZERO;
        if (isCorrect && question.getScore() != null) {
            scoreVal = new BigDecimal(question.getScore());
        }
        record.setScore(scoreVal);

        this.save(record);

        LambdaUpdateWrapper<Question> upd = new LambdaUpdateWrapper<>();
        upd.eq(Question::getId, questionId);
        upd.setSql("submit_count = submit_count + 1");
        questionMapper.update(null, upd);

        return record;
    }

    @Override
    public Page<QuizRecord> getRecords(Long userId, Integer page, Integer size) {
        Page<QuizRecord> p = new Page<>(page, size);
        LambdaQueryWrapper<QuizRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QuizRecord::getUserId, userId);
        wrapper.orderByDesc(QuizRecord::getCreatedAt);
        return this.page(p, wrapper);
    }

    @Override
    public Object getStatistics(Long userId) {
        Map<String, Object> stats = new HashMap<>();
        long totalQuestions = this.lambdaQuery()
                .eq(QuizRecord::getUserId, userId)
                .count();
        long correctCount = this.lambdaQuery()
                .eq(QuizRecord::getUserId, userId)
                .gt(QuizRecord::getScore, BigDecimal.ZERO)
                .count();
        BigDecimal totalScore = this.lambdaQuery()
                .eq(QuizRecord::getUserId, userId)
                .list()
                .stream()
                .map(QuizRecord::getScore)
                .filter(score -> score != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.put("totalQuestions", totalQuestions);
        stats.put("correctCount", correctCount);
        stats.put("totalScore", totalScore);
        return stats;
    }
}
