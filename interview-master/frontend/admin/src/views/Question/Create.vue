<template>
  <div class="create-question">
    <h2>新建题目</h2>
    <el-form :model="form" label-width="100px" style="max-width:800px">
      <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
      <el-form-item label="类型">
        <el-select v-model="form.type" style="width:200px">
          <el-option label="选择题" :value="1" />
          <el-option label="编程题" :value="2" />
          <el-option label="简答题" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="难度">
        <el-select v-model="form.difficulty" style="width:200px">
          <el-option label="简单" :value="1" />
          <el-option label="中等" :value="2" />
          <el-option label="困难" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="内容">
        <el-input v-model="form.content" type="textarea" rows="6" />
      </el-form-item>
      <el-form-item label="答案">
        <el-input v-model="form.answer" type="textarea" rows="4" />
      </el-form-item>

      <div v-if="form.type === 1" class="options">
        <h4>选择题选项</h4>
        <div v-for="(opt, idx) in options" :key="idx" class="option-item">
          <el-input v-model="opt.key" style="width:60px" placeholder="A" />
          <el-input v-model="opt.content" style="flex:1" placeholder="选项内容" />
          <el-checkbox v-model="opt.correct">正确答案</el-checkbox>
        </div>
        <el-button @click="addOption">添加选项</el-button>
      </div>

      <el-form-item>
        <el-button type="primary" @click="handleSubmit">创建</el-button>
        <el-button @click="$router.back()">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { createQuestion } from '../../api/dashboard'

const router = useRouter()
const form = reactive({ title: '', type: 1, difficulty: 1, content: '', answer: '' })
const options = ref([
  { key: 'A', content: '', correct: false },
  { key: 'B', content: '', correct: false },
  { key: 'C', content: '', correct: false },
  { key: 'D', content: '', correct: false }
])

const addOption = () => {
  const keys = ['A','B','C','D','E','F']
  options.value.push({ key: keys[options.value.length], content: '', correct: false })
}

const handleSubmit = async () => {
  if (!form.title || !form.content) {
    ElMessage.warning('请填写标题和内容')
    return
  }
  try {
    const correctKeys = options.value.filter(o => o.correct).map(o => o.key).join(',')
    const opts = options.value.map((o, i) => ({ questionId: 0, optionKey: o.key, optionContent: o.content, isCorrect: o.correct ? 1 : 0 }))
    await createQuestion({ ...form, answer: correctKeys, options: opts })
    ElMessage.success('创建成功')
    router.push('/questions')
  } catch (e) { }
}
</script>

<style scoped>
.create-question { padding: 20px; }
h2 { margin-bottom: 20px; }
.options { margin: 20px 0; padding: 20px; background: #f9fafb; border-radius: 8px; }
.options h4 { margin-bottom: 15px; }
.option-item { display: flex; gap: 10px; margin-bottom: 10px; align-items: center; }
</style>
