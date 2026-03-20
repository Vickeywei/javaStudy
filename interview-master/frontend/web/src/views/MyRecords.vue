<template>
  <div class="page">
    <h2>答题记录</h2>
    <el-table :data="records">
      <el-table-column prop="questionId" label="题目" />
      <el-table-column prop="isCorrect" label="结果">
        <template #default="{ row }">
          <el-tag :type="row.isCorrect === 1 ? 'success' : 'danger'">{{ row.isCorrect === 1 ? '正确' : '错误' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="score" label="得分" />
      <el-table-column prop="createdAt" label="时间" />
    </el-table>
  </div>
</template>
<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getRecords } from '../api/question'
const records = ref<any[]>([])
onMounted(async () => { const r = await getRecords({ page: 1, size: 20 }); records.value = r.data?.records || [] })
</script>
<style scoped>.page { padding: 30px; background: #fff; margin: 20px; border-radius: 8px; }</style>
