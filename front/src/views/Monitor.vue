<template>
  <div class="placeholder-page">
    <a-result title="实时监控">
      <template #icon>
        <DashboardOutlined style="font-size: 72px; color: #1677ff" />
      </template>
      <template #extra>
        <a-button type="primary" @click="$router.push('/devices')">
          前往设备列表
        </a-button>
      </template>
    </a-result>
  </div>
</template>

<script setup>
import { DashboardOutlined } from '@ant-design/icons-vue'
</script>

<style scoped>
.placeholder-page {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 400px;
}
</style>
