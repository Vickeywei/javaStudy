<template>
  <div class="page">
    <h2>提交题目</h2>
    <el-form :model="form" label-width="80px">
      <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
      <el-form-item label="内容"><el-input v-model="form.content" type="textarea" rows="8" /></el-form-item>
      <el-form-item label="答案"><el-input v-model="form.answer" type="textarea" rows="4" /></el-form-item>
      <el-form-item><el-button type="primary" @click="handleSubmit">提交</el-button></el-form-item>
    </el-form>
  </div>
</template>
<script setup lang="ts">
import { reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { submitQuestion } from '../api/question'
const form = reactive({ title: '', content: '', answer: '' })
const handleSubmit = async () => {
  await submitQuestion(form)
  ElMessage.success('提交成功')
  form.title = ''; form.content = ''; form.answer = ''
}
</script>
<style scoped>.page { padding: 30px; background: #fff; margin: 20px; border-radius: 8px; }</style>
