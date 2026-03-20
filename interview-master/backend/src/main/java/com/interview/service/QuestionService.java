package com.interview.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.entity.Question;
import com.interview.entity.QuestionOption;
import java.util.List;

public interface QuestionService {
    Page<Question> listPage(int page, int size, Integer status, Integer difficulty);
    Question getById(Long id);
    List<QuestionOption> getOptions(Long questionId);
    Long create(Question question);
    void update(Long id, Question question);
    void review(Long id, Integer status);
    void incrementSubmitCount(Long id);
}
