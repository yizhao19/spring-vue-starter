<template>
  <el-container>
    <el-header class="header">
      <span>spring-vue-starter</span>
      <el-button text @click="onLogout">退出登录</el-button>
    </el-header>
    <el-main>
      <el-card>
        <h3>登录成功 ✅</h3>
        <p>后端返回的当前用户：{{ profile?.username }}（{{ profile?.role }}）</p>
        <p>这条链路验证了：Vue 路由守卫 → Pinia 状态 → Axios 拦截器带 Token → Spring Security JWT 鉴权 → 统一响应解包。</p>
      </el-card>
    </el-main>
  </el-container>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import http from '../api/http'
import { useAuthStore } from '../stores/auth'

const profile = ref(null)
const router = useRouter()
const auth = useAuthStore()

onMounted(async () => {
  profile.value = await http.get('/profile')
})

function onLogout() {
  auth.logout()
  router.push('/login')
}
</script>

<style scoped>
.header { display: flex; justify-content: space-between; align-items: center; background: #0f172a; color: #fff; }
</style>
