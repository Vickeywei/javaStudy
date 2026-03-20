<template>
  <div class="page">
    <h2>我的收藏</h2>
    <div v-for="q in favorites" :key="q.id" class="item" @click="router.push(`/question/${q.id}`)">{{ q.title }}</div>
  </div>
</template>
<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getFavorites } from '../api/question'
const router = useRouter()
const favorites = ref<any[]>([])
onMounted(async () => { const r = await getFavorites(); favorites.value = r.data || [] })
</script>
<style scoped>.page { padding: 30px; background: #fff; margin: 20px; border-radius: 8px; }
.item { padding: 15px; border-bottom: 1px solid #eee; cursor: pointer; }</style>
