package com.interview.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@TableName("ads")
public class Ad implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long advertiserId;
    private Long positionId;
    private String title;
    private String content;
    private String linkUrl;
    private Integer type;
    private Integer dailyBudget;
    private Integer totalBudget;
    private Integer showCount;
    private Integer clickCount;
    private Integer status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAdvertiserId() { return advertiserId; }
    public void setAdvertiserId(Long advertiserId) { this.advertiserId = advertiserId; }
    public Long getPositionId() { return positionId; }
    public void setPositionId(Long positionId) { this.positionId = positionId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getLinkUrl() { return linkUrl; }
    public void setLinkUrl(String linkUrl) { this.linkUrl = linkUrl; }
    public Integer getType() { return type; }
    public void setType(Integer type) { this.type = type; }
    public Integer getDailyBudget() { return dailyBudget; }
    public void setDailyBudget(Integer dailyBudget) { this.dailyBudget = dailyBudget; }
    public Integer getTotalBudget() { return totalBudget; }
    public void setTotalBudget(Integer totalBudget) { this.totalBudget = totalBudget; }
    public Integer getShowCount() { return showCount; }
    public void setShowCount(Integer showCount) { this.showCount = showCount; }
    public Integer getClickCount() { return clickCount; }
    public void setClickCount(Integer clickCount) { this.clickCount = clickCount; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public LocalDateTime getStartDate() { return startDate; }
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }
    public LocalDateTime getEndDate() { return endDate; }
    public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
