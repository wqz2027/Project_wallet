<template>
  <div>
    <header class="header">
      <h2 style="font-size: 18px; font-weight: 600;">交易流水</h2>
      <div class="user-info">
        <span class="username">欢迎，{{ username }}</span>
        <button class="btn btn-danger" @click="handleLogout">退出登录</button>
      </div>
    </header>
    <main class="container">
      <div class="card">
        <div v-if="loading" class="loading">加载中...</div>
        <ul v-else-if="transactions.length > 0" class="transaction-list">
          <li v-for="item in transactions" :key="item.id" class="transaction-item">
            <div class="info">
              <span class="remark">{{ item.remark }}</span>
              <span class="time">{{ item.createTime }}</span>
            </div>
            <span :class="['amount', item.type === 0 ? 'income' : 'expense']">
              {{ item.type === 0 ? '+' : '-' }}¥{{ item.amount }}
            </span>
          </li>
        </ul>
        <div v-else class="loading">暂无交易记录</div>
      </div>
      <div style="text-align: center;">
        <router-link to="/wallet" class="btn btn-link">&larr; 返回钱包首页</router-link>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '../utils/request'
import { getUsername, removeToken } from '../utils/auth'

const router = useRouter()

const username = ref(getUsername() || '')
const loading = ref(false)
const transactions = ref([])

const fetchTransactions = async () => {
  loading.value = true
  try {
    const res = await request.get('/transaction/list')
    transactions.value = res.data
  } catch (error) {
    console.error('获取交易记录失败:', error)
  } finally {
    loading.value = false
  }
}

const handleLogout = async () => {
  try {
    await request.post('/user/logout')
  } catch (error) {
    console.error('退出登录失败:', error)
  } finally {
    removeToken()
    router.push('/login')
  }
}

onMounted(() => {
  fetchTransactions()
})
</script>