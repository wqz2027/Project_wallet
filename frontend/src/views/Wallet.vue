<template>
  <div>
    <header class="header">
      <div></div>
      <div class="user-info">
        <span class="username">欢迎，{{ username }}</span>
        <button class="btn btn-danger" @click="handleLogout">退出登录</button>
      </div>
    </header>
    <main class="container">
      <div class="balance-card">
        <div class="label">钱包总余额</div>
        <div class="amount">¥{{ balance }}</div>
      </div>

      <div class="card">
        <h3 class="section-title">最近交易记录</h3>
        <div v-if="loading" class="loading">加载中...</div>
        <ul v-else class="transaction-list">
          <li v-for="item in recentTransactions" :key="item.id" class="transaction-item">
            <div class="info">
              <span class="remark">{{ item.remark }}</span>
              <span class="time">{{ item.createTime }}</span>
            </div>
            <span :class="['amount', item.type === 0 ? 'income' : 'expense']">
              {{ item.type === 0 ? '+' : '-' }}¥{{ item.amount }}
            </span>
          </li>
        </ul>
        <div class="view-all">
          <router-link to="/transactions" class="btn btn-link">查看全部流水 &rarr;</router-link>
        </div>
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
const balance = ref('0.00')
const loading = ref(false)
const recentTransactions = ref([])

const fetchWalletInfo = async () => {
  try {
    const res = await request.get('/wallet/info')
    balance.value = res.data.balance
  } catch (error) {
    console.error('获取钱包信息失败:', error)
  }
}

const fetchRecentTransactions = async () => {
  loading.value = true
  try {
    const res = await request.get('/transaction/list', {
      params: { limit: 3 }
    })
    recentTransactions.value = res.data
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
  fetchWalletInfo()
  fetchRecentTransactions()
})
</script>