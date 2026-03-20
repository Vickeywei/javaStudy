package com.interview.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("quiz_records")
public class QuizRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long questionId;
    @TableField(exist = false)
    private String answerText;
    @TableField(exist = false)
    private String codeText;
    @TableField(exist = false)
    private Integer isCorrect;
    private BigDecimal score;
    private Integer timeSpent;
    @TableField(exist = false)
    private Integer submitType;
    @TableField(exist = false)
    private String ipAddress;
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    public String getAnswerText() { return answerText; }
    public void setAnswerText(String answerText) { this.answerText = answerText; }
    public String getCodeText() { return codeText; }
    public void setCodeText(String codeText) { this.codeText = codeText; }
    public Integer getIsCorrect() {
        if (isCorrect != null) {
            return isCorrect;
        }
        if (score == null) {
            return null;
        }
        return score.compareTo(BigDecimal.ZERO) > 0 ? 1 : 2;
    }
    public void setIsCorrect(Integer isCorrect) { this.isCorrect = isCorrect; }
    public BigDecimal getScore() { return score; }
    public void setScore(BigDecimal score) { this.score = score; }
    public Integer getTimeSpent() { return timeSpent; }
    public void setTimeSpent(Integer timeSpent) { this.timeSpent = timeSpent; }
    public Integer getSubmitType() { return submitType; }
    public void setSubmitType(Integer submitType) { this.submitType = submitType; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
