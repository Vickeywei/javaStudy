<template>
  <div class="question-list">
    <h2>题目列表</h2>
    <div class="toolbar">
      <el-select v-model="filters.status" placeholder="状态" clearable @change="handleFilterChange" style="width:150px">
        <el-option label="待审核" :value="1" />
        <el-option label="已发布" :value="2" />
        <el-option label="已下架" :value="3" />
      </el-select>
      <el-select v-model="filters.difficulty" placeholder="难度" clearable @change="handleFilterChange" style="width:150px">
        <el-option label="简单" :value="1" />
        <el-option label="中等" :value="2" />
        <el-option label="困难" :value="3" />
      </el-select>
      <el-button type="primary" @click="$router.push('/questions/create')">新建题目</el-button>
    </div>
    <el-table :data="questions" stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" show-overflow-tooltip />
      <el-table-column prop="type" label="类型" width="100">
        <template #default="{ row }">{{ ['', '选择题', '编程题', '简答题'][row.type] }}</template>
      </el-table-column>
      <el-table-column prop="difficulty" label="难度" width="100">
        <template #default="{ row }">
          <el-tag :type="{1:'success',2:'warning',3:'danger'}[row.difficulty]">
            {{ ['', '简单', '中等', '困难'][row.difficulty] }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="{1:'warning',2:'success',3:'info'}[row.status]">
            {{ ['', '待审核', '已发布', '已下架'][row.status] }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="submitCount" label="提交数" />
      <el-table-column prop="createdAt" label="创建时间" width="180" />
    </el-table>
    <el-pagination
      v-if="total > 0"
      v-model:current-page="page"
      :page-size="size"
      :total="total"
      layout="total, prev, pager, next"
      @current-change="loadQuestions"
      style="margin-top:20px;justify-content:center"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { getQuestions } from '../../api/dashboard'

const page = ref(1)
const size = ref(10)
const total = ref(0)
const questions = ref<any[]>([])
const filters = reactive({ status: null as number|null, difficulty: null as number|null })

onMounted(() => { loadQuestions() })

const loadQuestions = async () => {
  try {
    const res = await getQuestions({ page: page.value, size: size.value, ...filters })
    questions.value = res.data?.records || []
    total.value = res.data?.total || 0
  } catch (e) { }
}

const handleFilterChange = async () => {
  page.value = 1
  await loadQuestions()
}
</script>

<style scoped>
.question-list { padding: 20px; }
h2 { margin-bottom: 20px; }
.toolbar { display: flex; gap: 15px; margin-bottom: 20px; }
</style>
