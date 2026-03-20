<template>
  <el-card class="question-card" shadow="hover" @click="handleClick">
    <div class="card-header">
      <h4 class="question-title">{{ question.title }}</h4>
      <el-tag
        :type="getDifficultyType(question.difficulty)"
        size="small"
      >
        {{ getDifficultyText(question.difficulty) }}
      </el-tag>
    </div>
    
    <div class="card-meta">
      <span class="category-tag">
        <el-icon><Folder /></el-icon>
        {{ question.categoryName }}
      </span>
      <span class="type-tag">
        {{ question.type === 'choice' ? '选择题' : '编程题' }}
      </span>
    </div>

    <div class="card-stats">
      <div class="stat-item">
        <span class="stat-label">正确率</span>
        <span class="stat-value" :class="getRateClass(question.answerRate)">
          {{ (question.answerRate * 100).toFixed(1) }}%
        </span>
      </div>
      <div class="stat-item">
        <span class="stat-label">作答人数</span>
        <span class="stat-value">{{ question.totalAnswered }}</span>
      </div>
    </div>

    <div class="card-tags" v-if="question.tags?.length">
      <el-tag
        v-for="tag in question.tags.slice(0, 3)"
        :key="tag"
        size="small"
        effect="plain"
      >
        {{ tag }}
      </el-tag>
    </div>
  </el-card>
</template>

<script setup lang="ts">
import { Folder } from '@element-plus/icons-vue'
import type { Question } from '@/api/question'

const props = defineProps<{
  question: Question
}>()

const emit = defineEmits<{
  (e: 'click', question: Question): void
}>()

const getDifficultyType = (difficulty: string) => {
  switch (difficulty) {
    case 'easy': return 'success'
    case 'medium': return 'warning'
    case 'hard': return 'danger'
    default: return 'info'
  }
}

const getDifficultyText = (difficulty: string) => {
  switch (difficulty) {
    case 'easy': return '简单'
    case 'medium': return '中等'
    case 'hard': return '困难'
    default: return difficulty
  }
}

const getRateClass = (rate: number) => {
  if (rate >= 0.7) return 'rate-high'
  if (rate >= 0.4) return 'rate-medium'
  return 'rate-low'
}

const handleClick = () => {
  emit('click', props.question)
}
</script>

<style scoped>
.question-card {
  cursor: pointer;
  transition: all 0.3s;
  margin-bottom: 15px;
}

.question-card:hover {
  transform: translateY(-2px);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 12px;
}

.question-title {
  font-size: 16px;
  font-weight: 500;
  color: var(--text-primary);
  flex: 1;
  margin-right: 10px;
  line-height: 1.4;
}

.card-meta {
  display: flex;
  gap: 15px;
  margin-bottom: 12px;
  font-size: 13px;
  color: var(--text-secondary);
}

.category-tag,
.type-tag {
  display: flex;
  align-items: center;
  gap: 4px;
}

.card-stats {
  display: flex;
  gap: 30px;
  margin-bottom: 12px;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.stat-label {
  font-size: 13px;
  color: var(--text-secondary);
}

.stat-value {
  font-weight: 500;
  font-size: 14px;
}

.rate-high {
  color: #67C23A;
}

.rate-medium {
  color: #E6A23C;
}

.rate-low {
  color: #F56C6C;
}

.card-tags {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}
</style>
