<template>
  <div class="ad-advertiser">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>广告主管理</span>
          <el-button type="primary" @click="handleCreate">新增广告主</el-button>
        </div>
      </template>

      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="广告主名称" min-width="150" />
        <el-table-column prop="contact" label="联系人" width="120" />
        <el-table-column prop="phone" label="联系电话" width="150" />
        <el-table-column prop="adCount" label="广告数量" width="100">
          <template #default="{ row }">
            <el-tag type="info">{{ row.adCount }} 个</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="totalSpend" label="累计消费" width="120">
          <template #default="{ row }">
            ¥{{ row.totalSpend.toLocaleString() }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 'active' ? 'success' : 'info'" size="small">
              {{ row.status === 'active' ? '正常' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="180" />
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button :type="row.status === 'active' ? 'warning' : 'success'" size="small" @click="handleToggleStatus(row)">
              {{ row.status === 'active' ? '禁用' : '启用' }}
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.pageSize"
          :total="pagination.total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>

    <!-- 新建/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑广告主' : '新增广告主'" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="广告主名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入广告主名称" />
        </el-form-item>
        <el-form-item label="联系人" prop="contact">
          <el-input v-model="form.contact" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入联系电话" />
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
  { id: 1, name: '阿里巴巴', contact: '张经理', phone: '13800138000', adCount: 5, totalSpend: 50000, status: 'active', createdAt: '2024-01-01 10:00:00' },
  { id: 2, name: '腾讯科技', contact: '李经理', phone: '13900139000', adCount: 3, totalSpend: 35000, status: 'active', createdAt: '2024-01-05 10:00:00' },
  { id: 3, name: '字节跳动', contact: '王经理', phone: '13700137000', adCount: 4, totalSpend: 42000, status: 'active', createdAt: '2024-01-10 10:00:00' },
  { id: 4, name: '百度在线', contact: '赵经理', phone: '13600136000', adCount: 2, totalSpend: 20000, status: 'disabled', createdAt: '2024-01-15 10:00:00' }
])

const pagination = reactive({
  page: 1,
  pageSize: 10,
  total: 4
})

const form = reactive({
  name: '',
  contact: '',
  phone: ''
})

const rules: FormRules = {
  name: [{ required: true, message: '请输入广告主名称', trigger: 'blur' }],
  contact: [{ required: true, message: '请输入联系人', trigger: 'blur' }],
  phone: [{ required: true, message: '请输入联系电话', trigger: 'blur' }]
}

const handleCreate = () => {
  isEdit.value = false
  form.name = ''
  form.contact = ''
  form.phone = ''
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleToggleStatus = (row: any) => {
  row.status = row.status === 'active' ? 'disabled' : 'active'
  ElMessage.success(`${row.status === 'active' ? '启用' : '禁用'}成功`)
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate((valid) => {
    if (!valid) return
    ElMessage.success(isEdit.value ? '编辑成功' : '新增成功')
    dialogVisible.value = false
  })
}

const handleSizeChange = (val: number) => {
  pagination.pageSize = val
}

const handlePageChange = (val: number) => {
  pagination.page = val
}
</script>

<style scoped>
.ad-advertiser {
  height: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
