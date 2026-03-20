<template>
  <div class="user-analysis">
    <el-row :gutter="20" class="stat-cards">
      <el-col :span="6">
        <DashboardCard title="总用户数" :value="stats.totalUsers" icon="User" bg-color="#E6F7FF" icon-color="#1890FF" />
      </el-col>
      <el-col :span="6">
        <DashboardCard title="日活用户" :value="stats.dailyActive" icon="UserFilled" bg-color="#F6FFED" icon-color="#52C41A" />
      </el-col>
      <el-col :span="6">
        <DashboardCard title="周活用户" :value="stats.weeklyActive" icon="User" bg-color="#FFF7E6" icon-color="#FAAD14" />
      </el-col>
      <el-col :span="6">
        <DashboardCard title="月活用户" :value="stats.monthlyActive" icon="Avatar" bg-color="#F9F0FF" icon-color="#722ED1" />
      </el-col>
    </el-row>

    <el-row :gutter="20" class="chart-row">
      <el-col :span="12">
        <div class="dashboard-card">
          <h3>用户增长趋势</h3>
          <LineChart :options="growthTrendOptions" height="300px" />
        </div>
      </el-col>
      <el-col :span="12">
        <div class="dashboard-card">
          <h3>用户留存率</h3>
          <LineChart :options="retentionOptions" height="300px" />
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="20">
      <el-col :span="12">
        <div class="dashboard-card">
          <h3>用户设备分布</h3>
          <PieChart :options="deviceOptions" height="300px" />
        </div>
      </el-col>
      <el-col :span="12">
        <div class="dashboard-card">
          <h3>用户来源分布</h3>
          <PieChart :options="sourceOptions" height="300px" />
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { reactive, computed } from 'vue'
import DashboardCard from '@/components/DashboardCard.vue'
import LineChart from '@/components/Charts/LineChart.vue'
import PieChart from '@/components/Charts/PieChart.vue'

const stats = reactive({
  totalUsers: 12580,
  dailyActive: 3580,
  weeklyActive: 8920,
  monthlyActive: 10560
})

const growthTrendOptions = computed(() => ({
  tooltip: { trigger: 'axis' },
  grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
  xAxis: {
    type: 'category',
    boundaryGap: false,
    data: ['1月', '2月', '3月', '4月', '5月', '6月', '7月', '8月', '9月', '10月', '11月', '12月']
  },
  yAxis: { type: 'value' },
  series: [
    {
      name: '新增用户',
      type: 'line',
      smooth: true,
      data: [820, 932, 901, 1234, 1290, 1330, 1520, 1890, 2100, 2350, 2620, 2900],
      areaStyle: { color: 'rgba(64, 158, 255, 0.2)' },
      itemStyle: { color: '#409EFF' }
    },
    {
      name: '总用户',
      type: 'line',
      smooth: true,
      data: [820, 1752, 2653, 3887, 5177, 6507, 8027, 9917, 12017, 14367, 16987, 19887],
      itemStyle: { color: '#67C23A' }
    }
  ]
}))

const retentionOptions = computed(() => ({
  tooltip: { trigger: 'axis' },
  grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
  xAxis: { type: 'category', data: ['次日', '3日', '7日', '14日', '30日', '60日', '90日'] },
  yAxis: { type: 'value', max: 100, axisLabel: { formatter: '{value}%' } },
  series: [
    {
      name: '留存率',
      type: 'bar',
      data: [68, 52, 45, 38, 32, 28, 25],
      itemStyle: { color: '#409EFF' }
    }
  ]
}))

const deviceOptions = computed(() => ({
  tooltip: { trigger: 'item', formatter: '{b}: {c} ({d}%)' },
  legend: { bottom: '5%', left: 'center' },
  series: [
    {
      type: 'pie',
      radius: ['40%', '70%'],
      avoidLabelOverlap: false,
      itemStyle: { borderRadius: 10, borderColor: '#fff', borderWidth: 2 },
      label: { show: false },
      emphasis: { label: { show: true, fontSize: 14, fontWeight: 'bold' } },
      data: [
        { value: 58, name: 'iOS', itemStyle: { color: '#409EFF' } },
        { value: 35, name: 'Android', itemStyle: { color: '#67C23A' } },
        { value: 7, name: 'Web', itemStyle: { color: '#E6A23C' } }
      ]
    }
  ]
}))

const sourceOptions = computed(() => ({
  tooltip: { trigger: 'item', formatter: '{b}: {c} ({d}%)' },
  legend: { bottom: '5%', left: 'center' },
  series: [
    {
      type: 'pie',
      radius: ['40%', '70%'],
      avoidLabelOverlap: false,
      itemStyle: { borderRadius: 10, borderColor: '#fff', borderWidth: 2 },
      label: { show: false },
      emphasis: { label: { show: true, fontSize: 14, fontWeight: 'bold' } },
      data: [
        { value: 45, name: 'App Store', itemStyle: { color: '#409EFF' } },
        { value: 30, name: 'Google Play', itemStyle: { color: '#67C23A' } },
        { value: 15, name: '官网', itemStyle: { color: '#E6A23C' } },
        { value: 10, name: '其他渠道', itemStyle: { color: '#909399' } }
      ]
    }
  ]
}))
</script>

<style scoped>
.user-analysis {
  height: 100%;
}

.stat-cards {
  margin-bottom: 20px;
}

.chart-row {
  margin-bottom: 20px;
}

.dashboard-card {
  background: #fff;
  border-radius: 4px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.dashboard-card h3 {
  font-size: 16px;
  color: #303133;
  margin-bottom: 15px;
}
</style>
