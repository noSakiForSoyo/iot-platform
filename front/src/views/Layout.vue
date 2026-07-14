<template>
  <a-layout class="layout">
    <!-- 侧边栏 -->
    <a-layout-sider
      v-model:collapsed="collapsed"
      collapsible
      theme="dark"
      breakpoint="lg"
    >
      <div class="logo">
        <span v-if="!collapsed">IoT 管理平台</span>
        <span v-else>IoT</span>
      </div>
      <a-menu
        v-model:selectedKeys="selectedKeys"
        theme="dark"
        mode="inline"
        @click="handleMenuClick"
      >
        <a-menu-item key="/devices">
          <template #icon><AppstoreOutlined /></template>
          <span>设备列表</span>
        </a-menu-item>
        <a-menu-item key="/monitor">
          <template #icon><DashboardOutlined /></template>
          <span>实时监控</span>
        </a-menu-item>
        <a-menu-item key="/alarms">
          <template #icon><AlertOutlined /></template>
          <span>告警记录</span>
        </a-menu-item>
      </a-menu>
    </a-layout-sider>

    <!-- 主内容区 -->
    <a-layout>
      <a-layout-header class="layout-header">
        <div class="header-right">
          <a-dropdown>
            <a-space>
              <a-avatar :size="32" style="background-color: #1677ff">
                {{ username }}
              </a-avatar>
              <span>{{ username }}</span>
            </a-space>
            <template #overlay>
              <a-menu @click="handleUserMenu">
                <a-menu-item key="logout">
                  <template #icon><LogoutOutlined /></template>
                  退出登录
                </a-menu-item>
              </a-menu>
            </template>
          </a-dropdown>
        </div>
      </a-layout-header>

      <a-layout-content class="layout-content">
        <router-view />
      </a-layout-content>
    </a-layout>
  </a-layout>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import {
  AppstoreOutlined,
  DashboardOutlined,
  AlertOutlined,
  LogoutOutlined,
} from '@ant-design/icons-vue'

const router = useRouter()
const route = useRoute()

const collapsed = ref(false)
const selectedKeys = ref(['/devices'])
const username = '管理员'

// 同步菜单高亮
watch(
  () => route.path,
  (path) => {
    selectedKeys.value = [path]
  },
  { immediate: true },
)

const handleMenuClick = ({ key }) => {
  router.push(key)
}

const handleUserMenu = ({ key }) => {
  if (key === 'logout') {
    localStorage.removeItem('token')
    router.push('/login')
  }
}
</script>

<style scoped>
.layout {
  min-height: 100vh;
}

.logo {
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  white-space: nowrap;
  overflow: hidden;
}

.layout-header {
  background: #fff;
  padding: 0 24px;
  display: flex;
  align-items: center;
  justify-content: flex-end;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.header-right {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.layout-content {
  margin: 24px;
  padding: 24px;
  background: #fff;
  border-radius: 4px;
  min-height: calc(100vh - 112px);
}
</style>
