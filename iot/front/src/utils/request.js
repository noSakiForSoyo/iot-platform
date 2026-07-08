import axios from 'axios'
import { message } from 'ant-design-vue'

const request = axios.create({
  baseURL: '/api/',
  timeout: 15000,
})

// 请求拦截器：携带 Token
request.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => Promise.reject(error),
)

// 响应拦截器：统一错误处理
request.interceptors.response.use(
  (response) => {
    const res = response.data
    // 如果后端用 code 字段判断业务状态，可在此处理
    return res
  },
  (error) => {
    if (error.response) {
      const { status } = error.response
      switch (status) {
        case 401:
          localStorage.removeItem('token')
          message.error('登录已过期，请重新登录')
          // 跳转登录页（避免在登录页重复跳转）
          if (window.location.hash !== '#/login') {
            window.location.hash = '#/login'
          }
          break
        case 403:
          message.error('没有权限访问')
          break
        case 500:
          message.error('服务器内部错误')
          break
        default:
          message.error(error.response.data?.message || '请求失败')
      }
    } else {
      message.error('网络连接异常')
    }
    return Promise.reject(error)
  },
)

export default request
