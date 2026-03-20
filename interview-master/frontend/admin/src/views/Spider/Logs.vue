<template>
  <div class="spider-logs">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>爬取日志</span>
          <el-button type="danger" @click="handleClear">清空日志</el-button>
        </div>
      </template>

      <!-- 筛选栏 -->
      <div class="search-bar">
        <el-select v-model="filters.source" placeholder="来源" clearable style="width: 150px">
          <el-option label="LeetCode中国" value="leetcode" />
          <el-option label="牛客网" value="nowcoder" />
          <el-option label="掘金" value="juejin" />
        </el-select>
        <el-select v-model="filters.level" placeholder="日志级别" clearable style="width: 120px">
          <el-option label="INFO" value="info" />
          <el-option label="WARNING" value="warning" />
          <el-option label="ERROR" value="error" />
        </el-select>
        <el-date-picker
          v-model="filters.dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          value-format="YYYY-MM-DD"
          style="width: 240px"
        />
        <el-button type="primary" @click="handleSearch">筛选</el-button>
        <el-button @click="handleReset">重置</el-button>
      </div>

      <!-- 日志表格 -->
      <el-table :data="tableData" v-loading="loading" stripe :height="tableHeight">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="source" label="来源" width="120">
          <template #default="{ row }">
            <el-tag size="small">{{ getSourceLabel(row.source) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="level" label="级别" width="100">
          <template #default="{ row }">
            <el-tag :type="getLevelTagType(row.level)" size="small">
              {{ row.level }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="message" label="日志内容" min-width="300" show-overflow-tooltip />
        <el-table-column prop="detail" label="详情" width="100">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleViewDetail(row)">查看</el-button>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="时间" width="180" />
      </el-table>

      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.pageSize"
          :total="pagination.total"
          :page-sizes="[20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>

    <!-- 日志详情对话框 -->
    <el-dialog v-model="detailDialogVisible" title="日志详情" width="600px">
      <el-descriptions :column="1" border v-if="currentLog">
        <el-descriptions-item label="来源">{{ getSourceLabel(currentLog.source) }}</el-descriptions-item>
        <el-descriptions-item label="级别">
          <el-tag :type="getLevelTagType(currentLog.level)" size="small">{{ currentLog.level }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="时间">{{ currentLog.createdAt }}</el-descriptions-item>
        <el-descriptions-item label="日志内容">
          <pre class="log-content">{{ currentLog.message }}</pre>
        </el-descriptions-item>
        <el-descriptions-item label="详细信息">
          <pre class="log-detail">{{ currentLog.detail || '无' }}</pre>
        </el-descriptions-item>
      </el-descriptions>
      <template #footer>
        <el-button @click="detailDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const detailDialogVisible = ref(false)
const currentLog = ref<any>(null)
const tableHeight = ref('calc(100vh - 380px)')

const tableData = ref([
  { id: 1, source: 'leetcode', level: 'INFO', message: '开始爬取 LeetCode 中国算法题库', detail: 'URL: https://leetcode.cn/problemset/', createdAt: '2024-01-15 10:00:00' },
  { id: 2, source: 'leetcode', level: 'INFO', message: '成功解析题目列表页面', detail: '共获取 100 道题目', createdAt: '2024-01-15 10:00:05' },
  { id: 3, source: 'leetcode', level: 'WARNING', message: '部分题目解析失败', detail: '题号 #1234, #5678 解析超时', createdAt: '2024-01-15 10:01:30' },
  { id: 4, source: 'leetcode', level: 'ERROR', message: '网络请求失败', detail: 'Connection timeout after 30000ms', createdAt: '2024-01-15 10:02:00' },
  { id: 5, source: 'nowcoder', level: 'INFO', message: '牛客网爬取完成', detail: '新增题目: 50, 更新题目: 20', createdAt: '2024-01-15 09:00:00' },
  { id: 6, source: 'juejin', level: 'INFO', message: '掘金爬取任务已启动', detail: '目标: 算法/前端/后端', createdAt: '2024-01-15 08:30:00' },
  { id: 7, source: 'juejin', level: 'WARNING', message: '反爬虫机制触发', detail: '请求被拦截，需要验证码', createdAt: '2024-01-15 08:35:00' },
  { id: 8, source: 'juejin', level: 'INFO', message: '切换代理IP重试', detail: '使用代理池第 3 个IP', createdAt: '2024-01-15 08:36:00' },
  { id: 9, source: 'github', level: 'INFO', message: 'GitHub仓库同步完成', detail: 'Star数: 12500, Fork数: 3200', createdAt: '2024-01-14 20:00:00' },
  { id: 10, source: 'github', level: 'ERROR', message: 'API请求频率超限', detail: 'Rate limit exceeded', createdAt: '2024-01-14 20:05:00' }
])

const filters = reactive({
  source: '',
  level: '',
  dateRange: [] as string[]
})

const pagination = reactive({
  page: 1,
  pageSize: 20,
  total: 100
})

const getSourceLabel = (source: string) => {
  const map: Record<string, string> = { github: 'GitHub', leetcode: 'LeetCode', nowcoder: '牛客网', juejin: '掘金' }
  return map[source] || source
}

const getLevelTagType = (level: string) => {
  const map: Record<string, string> = { info: 'primary', warning: 'warning', error: 'danger' }
  return map[level] as any || 'info'
}

const handleSearch = () => {
  loading.value = true
  setTimeout(() => {
    loading.value = false
  }, 500)
}

const handleReset = () => {
  filters.source = ''
  filters.level = ''
  filters.dateRange = []
  handleSearch()
}

const handleViewDetail = (row: any) => {
  currentLog.value = row
  detailDialogVisible.value = true
}

const handleClear = async () => {
  try {
    await ElMessageBox.confirm('确定要清空所有日志吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    ElMessage.success('日志已清空')
  } catch {
    // 取消操作
  }
}

const handleSizeChange = (val: number) => {
  pagination.pageSize = val
}

const handlePageChange = (val: number) => {
  pagination.page = val
}
</script>

<style scoped>
.spider-logs {
  height: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-bar {
  margin-bottom: 20px;
  display: flex;
  gap: 10px;
  align-items: center;
  flex-wrap: wrap;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.log-content,
.log-detail {
  background: #f5f7fa;
  padding: 10px;
  border-radius: 4px;
  overflow-x: auto;
  font-family: 'Courier New', monospace;
  font-size: 12px;
  white-space: pre-wrap;
  word-break: break-all;
  margin: 0;
}
</style>
