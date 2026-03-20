<template>
  <div class="user-list">
    <h2>用户列表</h2>
    <div class="toolbar">
      <el-input v-model="keyword" placeholder="搜索用户名/邮箱" style="width:300px" @change="loadUsers" />
    </div>
    <el-table :data="users" stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="username" label="用户名" />
      <el-table-column prop="email" label="邮箱" />
      <el-table-column prop="role" label="角色" width="100">
        <template #default="{ row }">
          <el-tag :type="row.role === 3 ? 'danger' : row.role === 2 ? 'warning' : 'info'">
            {{ row.role === 3 ? '管理员' : row.role === 2 ? 'VIP' : '用户' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'">{{ row.status === 1 ? '正常' : '禁用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="totalScore" label="积分" />
      <el-table-column prop="createdAt" label="注册时间" />
      <el-table-column label="操作" width="150">
        <template #default="{ row }">
          <el-button size="small" @click="toggleStatus(row)">
            {{ row.status === 1 ? '禁用' : '启用' }}
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination v-if="total > 0" :current-page="page" :page-size="size" :total="total" layout="total, prev, pager, next" @current-change="loadUsers" style="margin-top:20px;justify-content:center" />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getUsers, updateUserStatus } from '../../api/dashboard'

const page = ref(1)
const size = ref(10)
const total = ref(0)
const keyword = ref('')
const users = ref<any[]>([])

onMounted(() => { loadUsers() })

const loadUsers = async () => {
  try {
    const res = await getUsers({ page: page.value, size: size.value, keyword: keyword.value })
    users.value = res.data?.records || []
    total.value = res.data?.total || 0
  } catch (e) { }
}

const toggleStatus = async (row: any) => {
  try {
    await updateUserStatus(row.id, row.status === 1 ? 2 : 1)
    ElMessage.success('操作成功')
    loadUsers()
  } catch (e) { }
}
</script>

<style scoped>
.user-list { padding: 20px; }
h2 { margin-bottom: 20px; }
.toolbar { margin-bottom: 20px; }
</style>
