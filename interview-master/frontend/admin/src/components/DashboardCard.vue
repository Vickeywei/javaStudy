<template>
  <div class="dashboard-card">
    <div class="stat-card">
      <div class="stat-icon" :style="{ backgroundColor: bgColor }">
        <el-icon :size="24" :color="iconColor"><component :is="icon" /></el-icon>
      </div>
      <div class="stat-info">
        <h3>{{ title }}</h3>
        <p>{{ value }}</p>
        <span v-if="trend" class="trend" :class="trend > 0 ? 'up' : 'down'">
          {{ trend > 0 ? '+' : '' }}{{ trend }}%
        </span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
defineProps<{
  title: string
  value: string | number
  icon: string
  bgColor?: string
  iconColor?: string
  trend?: number
}>()
</script>

<style scoped>
.dashboard-card {
  background: #fff;
  border-radius: 4px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.stat-card {
  display: flex;
  align-items: center;
  gap: 15px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-info h3 {
  font-size: 14px;
  color: #909399;
  margin-bottom: 8px;
}

.stat-info p {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

.trend {
  font-size: 12px;
  margin-top: 4px;
  display: inline-block;
}

.trend.up {
  color: #67C23A;
}

.trend.down {
  color: #F56C6C;
}
</style>
