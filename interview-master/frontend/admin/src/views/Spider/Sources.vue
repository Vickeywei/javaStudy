<template>
  <div class="spider-sources">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>来源管理</span>
          <el-button type="primary" @click="handleCreate">添加来源</el-button>
        </div>
      </template>

      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="来源名称" min-width="150" />
        <el-table-column prop="url" label="来源URL" min-width="250" show-overflow-tooltip />
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }">
            <el-tag size="small">{{ getTypeLabel(row.type) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="questionCount" label="题目数量" width="100">
          <template #default="{ row }">
            {{ row.questionCount }} 个
          </template>
        </el-table-column>
        <el-table-column prop="frequency" label="爬取频率" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 'active' ? 'success' : 'info'" size="small">
              {{ row.status === 'active' ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="lastCrawlAt" label="最后爬取" width="180" />
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="success" size="small" @click="handleCrawl(row)">爬取</el-button>
            <el-button :type="row.status === 'active' ? 'warning' : 'success'" size="small" @click="handleToggleStatus(row)">
              {{ row.status === 'active' ? '禁用' : '启用' }}
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 添加/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑来源' : '添加来源'" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="来源名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入来源名称" />
        </el-form-item>
        <el-form-item label="来源URL" prop="url">
          <el-input v-model="form.url" placeholder="请输入来源URL" />
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择类型" style="width: 100%">
            <el-option label="GitHub" value="github" />
            <el-option label="LeetCode" value="leetcode" />
            <el-option label="牛客网" value="nowcoder" />
            <el-option label="掘金" value="juejin" />
            <el-option label="知乎" value="zhihu" />
            <el-option label="其他" value="other" />
          </el-select>
        </el-form-item>
        <el-form-item label="爬取频率" prop="frequency">
          <el-input v-model="form.frequency" placeholder="如: 每天一次" />
        </el-form-item>
        <el-form-item label="选择器配置">
          <el-input v-model="form.selectorConfig" type="textarea" :rows="4" placeholder="请输入CSS选择器或XPath配置" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'

const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref<FormInstance>()

const tableData = ref([
  { id: 1, name: 'LeetCode中国', url: 'https://leetcode.cn/problemset/', type: 'leetcode', questionCount: 3000, frequency: '每天一次', status: 'active', lastCrawlAt: '2024-01-15 10:00:00' },
  { id: 2, name: '牛客网', url: 'https://www.nowcoder.com/ta/coding-interview', type: 'nowcoder', questionCount: 1500, frequency: '每天一次', status: 'active', lastCrawlAt: '2024-01-15 08:00:00' },
  { id: 3, name: '掘金算法题', url: 'https://juejin.cn/collection/712592856347767', type: 'juejin', questionCount: 800, frequency: '每周一次', status: 'active', lastCrawlAt: '2024-01-14 20:00:00' },
  { id: 4, name: 'GitHub算法题', url: 'https://github.com/azl397985856', type: 'github', questionCount: 500, frequency: '每周一次', status: 'disabled', lastCrawlAt: '2024-01-10 15:00:00' }
])

const form = reactive({
  name: '',
  url: '',
  type: '',
  frequency: '',
  selectorConfig: ''
})

const rules: FormRules = {
  name: [{ required: true, message: '请输入来源名称', trigger: 'blur' }],
  url: [{ required: true, message: '请输入来源URL', trigger: 'blur' }],
  type: [{ required: true, message: '请选择类型', trigger: 'change' }]
}

const getTypeLabel = (type: string) => {
  const map: Record<string, string> = { github: 'GitHub', leetcode: 'LeetCode', nowcoder: '牛客网', juejin: '掘金', zhihu: '知乎', other: '其他' }
  return map[type] || type
}

const handleCreate = () => {
  isEdit.value = false
  form.name = ''
  form.url = ''
  form.type = ''
  form.frequency = ''
  form.selectorConfig = ''
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleCrawl = (row: any) => {
  ElMessage.info(`开始爬取: ${row.name}`)
  // 实际项目中调用爬取API
}

const handleToggleStatus = (row: any) => {
  row.status = row.status === 'active' ? 'disabled' : 'active'
  ElMessage.success(`${row.status === 'active' ? '启用' : '禁用'}成功`)
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate((valid) => {
    if (!valid) return
    ElMessage.success(isEdit.value ? '编辑成功' : '添加成功')
    dialogVisible.value = false
  })
}
</script>

<style scoped>
.spider-sources {
  height: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
