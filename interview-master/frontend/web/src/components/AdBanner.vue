<template>
  <div class="ad-banner">
    <el-carousel :interval="4000" type="card" height="200px" v-if="banners.length > 1">
      <el-carousel-item v-for="(banner, index) in banners" :key="index">
        <div class="banner-item" :style="{ background: banner.bgColor }">
          <h3>{{ banner.title }}</h3>
          <p>{{ banner.subtitle }}</p>
        </div>
      </el-carousel-item>
    </el-carousel>
    <div class="banner-item single" v-else :style="{ background: banners[0]?.bgColor }">
      <h3>{{ banners[0]?.title }}</h3>
      <p>{{ banners[0]?.subtitle }}</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'

const banners = ref([
  {
    title: '面试题库',
    subtitle: '涵盖 Java、Python、Go 等多种语言面试题',
    bgColor: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)'
  },
  {
    title: '算法专项训练',
    subtitle: '从简单到困难，系统提升算法能力',
    bgColor: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)'
  },
  {
    title: '排行榜挑战',
    subtitle: '与全国开发者一较高下',
    bgColor: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)'
  }
])
</script>

<style scoped>
.ad-banner {
  margin-bottom: 30px;
}

.banner-item {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  height: 100%;
  color: white;
  text-align: center;
  border-radius: 8px;
  padding: 20px;
}

.banner-item.single {
  border-radius: 8px;
}

.banner-item h3 {
  font-size: 28px;
  margin-bottom: 10px;
}

.banner-item p {
  font-size: 16px;
  opacity: 0.9;
}

:deep(.el-carousel__item--card) {
  border-radius: 8px;
}

:deep(.el-carousel__item) {
  border-radius: 8px;
}
</style>
