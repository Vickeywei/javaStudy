<template>
  <div class="ad-report">
    <h2>广告报表</h2>
    <div class="summary">
      <el-row :gutter="20">
        <el-col :span="6"><div class="stat-card"><div class="value">12,345</div><div class="label">总展现量</div></div></el-col>
        <el-col :span="6"><div class="stat-card"><div class="value">1,234</div><div class="label">总点击量</div></div></el-col>
        <el-col :span="6"><div class="stat-card"><div class="value">10.0%</div><div class="label">平均点击率</div></div></el-col>
        <el-col :span="6"><div class="stat-card"><div class="value">¥5,678</div><div class="label">总收益</div></div></el-col>
      </el-row>
    </div>
    <div class="table-section">
      <h3>广告主消费明细</h3>
      <el-table :data="[]" stripe>
        <el-table-column prop="advertiser" label="广告主" />
        <el-table-column prop="showCount" label="展现量" />
        <el-table-column prop="clickCount" label="点击量" />
        <el-table-column prop="cost" label="消费金额" />
      </el-table>
    </div>
  </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
.ad-report { padding: 20px; }
h2, h3 { margin-bottom: 20px; }
.summary { margin-bottom: 30px; }
.stat-card { padding: 25px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); border-radius: 8px; color: #fff; text-align: center; }
.stat-card .value { font-size: 28px; font-weight: bold; }
.stat-card .label { margin-top: 8px; font-size: 14px; opacity: 0.9; }
.table-section { background: #fff; padding: 20px; border-radius: 8px; }
</style>
