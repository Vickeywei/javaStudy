<template>
  <div class="ad-list">
    <h2>广告列表</h2>
    <div class="toolbar">
      <el-button type="primary" @click="dialogVisible = true">新建广告</el-button>
    </div>
    <el-table :data="ads" stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="type" label="类型" width="100">
        <template #default="{ row }">{{ ['', '图片', '文字', '视频'][row.type] }}</template>
      </el-table-column>
      <el-table-column prop="showCount" label="展现" />
      <el-table-column prop="clickCount" label="点击" />
      <el-table-column prop="dailyBudget" label="每日预算" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="{1:'warning',2:'success',3:'info',4:'danger'}[row.status]">
            {{ ['', '待审核', '投放中', '暂停', '过期'][row.status] }}
          </el-tag>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="新建广告" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="类型">
          <el-select v-model="form.type" style="width:200px">
            <el-option label="图片" :value="1" />
            <el-option label="文字" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item label="内容"><el-input v-model="form.content" /></el-form-item>
        <el-form-item label="跳转链接"><el-input v-model="form.linkUrl" /></el-form-item>
        <el-form-item label="每日预算"><el-input-number v-model="form.dailyBudget" :precision="2" /></el-form-item>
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
import { getAds, createAd } from '../../api/dashboard'

const ads = ref<any[]>([])
const dialogVisible = ref(false)
const form = reactive({ title: '', type: 1, content: '', linkUrl: '', dailyBudget: 100 })

onMounted(async () => {
  try {
    const res = await getAds({ page: 1, size: 100 })
    ads.value = res.data?.records || []
  } catch (e) { }
})

const handleCreate = async () => {
  try {
    await createAd(form)
    ElMessage.success('创建成功')
    dialogVisible.value = false
  } catch (e) { }
}
</script>

<style scoped>
.ad-list { padding: 20px; }
h2 { margin-bottom: 20px; }
.toolbar { margin-bottom: 20px; }
</style>
