package com.interview.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.interview.common.result.Result;
import com.interview.entity.Favorite;
import com.interview.entity.Question;
import com.interview.mapper.FavoriteMapper;
import com.interview.mapper.QuestionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {

    @Autowired
    private FavoriteMapper favoriteMapper;

    @Autowired
    private QuestionMapper questionMapper;

    @GetMapping("/{userId}")
    public Result<List<Question>> list(@PathVariable Long userId) {
        List<Favorite> favorites = favoriteMapper.selectList(
            new LambdaQueryWrapper<Favorite>().eq(Favorite::getUserId, userId)
        );
        if (favorites.isEmpty()) {
            return Result.success(List.of());
        }
        List<Long> questionIds = favorites.stream()
            .map(Favorite::getQuestionId)
            .collect(Collectors.toList());
        List<Question> questions = questionMapper.selectBatchIds(questionIds);
        return Result.success(questions);
    }

    @PostMapping
    public Result<Void> add(@RequestBody FavoriteRequest request) {
        Favorite fav = new Favorite();
        fav.setUserId(request.getUserId());
        fav.setQuestionId(request.getQuestionId());
        favoriteMapper.insert(fav);
        return Result.success();
    }

    @DeleteMapping
    public Result<Void> remove(@RequestBody FavoriteRequest request) {
        favoriteMapper.delete(
            new LambdaQueryWrapper<Favorite>()
                .eq(Favorite::getUserId, request.getUserId())
                .eq(Favorite::getQuestionId, request.getQuestionId())
        );
        return Result.success();
    }

    @GetMapping("/check")
    public Result<Boolean> check(@RequestParam Long userId, @RequestParam Long questionId) {
        Favorite fav = favoriteMapper.selectOne(
            new LambdaQueryWrapper<Favorite>()
                .eq(Favorite::getUserId, userId)
                .eq(Favorite::getQuestionId, questionId)
        );
        return Result.success(fav != null);
    }

    public static class FavoriteRequest {
        private Long userId;
        private Long questionId;
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Long getQuestionId() { return questionId; }
        public void setQuestionId(Long questionId) { this.questionId = questionId; }
    }
}
