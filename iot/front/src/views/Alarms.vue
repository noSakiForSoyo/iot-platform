<template>
  <div class="placeholder-page">
    <a-result title="告警记录">
      <template #icon>
        <AlertOutlined style="font-size: 72px; color: #faad14" />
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
import { AlertOutlined } from '@ant-design/icons-vue'
</script>

<style scoped>
.placeholder-page {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 400px;
}
</style>
