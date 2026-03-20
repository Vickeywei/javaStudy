<template>
  <div class="ad-positions">
    <h2>广告位管理</h2>
    <div class="toolbar">
      <el-button type="primary" @click="dialogVisible = true">新建广告位</el-button>
    </div>
    <el-table :data="positions" stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="code" label="代码" />
      <el-table-column prop="name" label="名称" />
      <el-table-column prop="width" label="尺寸" width="120">
        <template #default="{ row }">{{ row.width }}x{{ row.height }}</template>
      </el-table-column>
      <el-table-column prop="defaultPrice" label="单价(元/天)" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '启用' : '禁用' }}</el-tag>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="新建广告位" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="位置代码"><el-input v-model="form.code" /></el-form-item>
        <el-form-item label="位置名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="宽度"><el-input-number v-model="form.width" /></el-form-item>
        <el-form-item label="高度"><el-input-number v-model="form.height" /></el-form-item>
        <el-form-item label="单价"><el-input-number v-model="form.defaultPrice" :precision="2" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleCreate">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getPositions, createPosition } from '../../api/dashboard'

const positions = ref<any[]>([])
const dialogVisible = ref(false)
const form = reactive({ code: '', name: '', width: 200, height: 300, defaultPrice: 100 })

onMounted(async () => {
  try {
    const res = await getPositions()
    positions.value = res.data || []
  } catch (e) { }
})

const handleCreate = async () => {
  try {
    await createPosition(form)
    ElMessage.success('创建成功')
    dialogVisible.value = false
    const res = await getPositions()
    positions.value = res.data || []
  } catch (e) { }
}
</script>

<style scoped>
.ad-positions { padding: 20px; }
h2 { margin-bottom: 20px; }
.toolbar { margin-bottom: 20px; }
</style>
