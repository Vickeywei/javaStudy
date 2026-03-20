<template>
  <div class="review-question">
    <h2>审核题目</h2>
    <el-table :data="questions" stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" show-overflow-tooltip />
      <el-table-column prop="difficulty" label="难度" width="100">
        <template #default="{ row }">{{ ['', '简单', '中等', '困难'][row.difficulty] }}</template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'warning' : 'success'">{{ row.status === 1 ? '待审核' : '已发布' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button type="success" size="small" @click="review(row.id, 2)">通过</el-button>
          <el-button type="danger" size="small" @click="review(row.id, 3)">拒绝</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getQuestions, reviewQuestion } from '../../api/dashboard'

const questions = ref<any[]>([])

onMounted(async () => {
  try {
    const res = await getQuestions({ page: 1, size: 100, status: 1 })
    questions.value = res.data?.records || []
  } catch (e) { }
})

const review = async (id: number, status: number) => {
  try {
    await ElMessageBox.confirm(`确定${status === 2 ? '通过' : '拒绝'}此题目吗？`)
    await reviewQuestion(id, status)
    ElMessage.success('操作成功')
    questions.value = questions.value.filter(q => q.id !== id)
  } catch (e) { }
}
</script>

<style scoped>
.review-question { padding: 20px; }
h2 { margin-bottom: 20px; }
</style>
