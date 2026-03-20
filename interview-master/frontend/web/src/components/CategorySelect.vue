<template>
  <div class="category-select">
    <div class="section-title">
      <h3>选择分类</h3>
    </div>
    <el-scrollbar height="400px">
      <div class="category-list">
        <div
          v-for="category in categories"
          :key="category.id"
          class="category-item"
          :class="{ active: selectedId === category.id }"
          @click="handleSelect(category.id)"
        >
          <span class="category-icon">{{ category.icon }}</span>
          <div class="category-info">
            <div class="category-name">{{ category.name }}</div>
            <div class="category-count">{{ category.questionCount }} 题</div>
          </div>
        </div>
      </div>
    </el-scrollbar>

    <div class="filter-section">
      <h4>难度筛选</h4>
      <el-radio-group v-model="difficulty" size="small" @change="handleDifficultyChange">
        <el-radio-button label="">全部</el-radio-button>
        <el-radio-button label="easy">简单</el-radio-button>
        <el-radio-button label="medium">中等</el-radio-button>
        <el-radio-button label="hard">困难</el-radio-button>
      </el-radio-group>
    </div>

    <div class="filter-section">
      <h4>题目类型</h4>
      <el-radio-group v-model="type" size="small" @change="handleTypeChange">
        <el-radio-button label="">全部</el-radio-button>
        <el-radio-button label="choice">选择题</el-radio-button>
        <el-radio-button label="programming">编程题</el-radio-button>
      </el-radio-group>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useQuizStore } from '@/stores/quiz'

const emit = defineEmits<{
  (e: 'change', params: { categoryId?: number; difficulty?: string; type?: string }): void
}>()

const quizStore = useQuizStore()

const categories = ref(quizStore.categories)
const selectedId = ref<number | undefined>(undefined)
const difficulty = ref('')
const type = ref('')

onMounted(() => {
  quizStore.fetchCategories().then(() => {
    categories.value = quizStore.categories
  })
})

const handleSelect = (id: number) => {
  selectedId.value = selectedId.value === id ? undefined : id
  emit('change', {
    categoryId: selectedId.value,
    difficulty: difficulty.value || undefined,
    type: type.value || undefined
  })
}

const handleDifficultyChange = () => {
  emit('change', {
    categoryId: selectedId.value,
    difficulty: difficulty.value || undefined,
    type: type.value || undefined
  })
}

const handleTypeChange = () => {
  emit('change', {
    categoryId: selectedId.value,
    difficulty: difficulty.value || undefined,
    type: type.value || undefined
  })
}
</script>

<style scoped>
.category-select {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.section-title h3 {
  margin-bottom: 15px;
  font-size: 16px;
  color: var(--text-primary);
}

.category-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 20px;
}

.category-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
  border: 1px solid transparent;
}

.category-item:hover {
  background: #f5f7fa;
}

.category-item.active {
  background: #ecf5ff;
  border-color: var(--primary-color);
}

.category-icon {
  font-size: 24px;
}

.category-name {
  font-weight: 500;
  color: var(--text-primary);
}

.category-count {
  font-size: 12px;
  color: var(--text-secondary);
}

.filter-section {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid var(--border-color);
}

.filter-section h4 {
  font-size: 14px;
  margin-bottom: 10px;
  color: var(--text-primary);
}
</style>
