<template>
  <div class="login-container">
    <div class="login-card">
      <h1 class="login-title">IoT 管理平台</h1>
      <a-form
        :model="form"
        :rules="rules"
        layout="vertical"
        @finish="handleLogin"
      >
        <a-form-item label="账号" name="username">
          <a-input
            v-model:value="form.username"
            placeholder="请输入账号"
            size="large"
          />
        </a-form-item>
        <a-form-item label="密码" name="password">
          <a-input-password
            v-model:value="form.password"
            placeholder="请输入密码"
            size="large"
          />
        </a-form-item>
        <a-form-item>
          <a-button
            type="primary"
            html-type="submit"
            size="large"
            :loading="loading"
            block
          >
            登 录
          </a-button>
        </a-form-item>
      </a-form>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { message } from 'ant-design-vue'
import request from '../utils/request'

const router = useRouter()
const loading = ref(false)

const form = reactive({
  username: '',
  password: '',
})

const rules = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
}

const handleLogin = async () => {
  loading.value = true
  try {
    const res = await request.post('/api/auth/login', {
      username: form.username,
      password: form.password,
    })
    // 假设后端返回 { token: 'xxx' } 或 { data: { token: 'xxx' } }
    const token = res.token || res.data?.token
    if (token) {
      localStorage.setItem('token', token)
      message.success('登录成功')
      router.push('/')
    } else {
      message.error('登录失败：未获取到 Token')
    }
  } catch {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-card {
  width: 400px;
  padding: 40px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.15);
}

.login-title {
  text-align: center;
  font-size: 24px;
  color: #333;
  margin-bottom: 32px;
}
</style>
