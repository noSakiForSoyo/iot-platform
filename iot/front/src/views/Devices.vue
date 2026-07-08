<template>
  <div class="devices-page">
    <div class="page-header">
      <h2>设备列表</h2>
      <a-button type="primary" @click="fetchDevices">
        <template #icon><ReloadOutlined /></template>
        刷新
      </a-button>
    </div>

    <a-table
      :columns="columns"
      :data-source="devices"
      :loading="loading"
      :pagination="pagination"
      row-key="id"
      @change="handleTableChange"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'status'">
          <a-tag :color="record.status === 'online' ? 'green' : 'red'">
            {{ record.status === 'online' ? '在线' : '离线' }}
          </a-tag>
        </template>
        <template v-if="column.key === 'action'">
          <a-button type="link" size="small">详情</a-button>
        </template>
      </template>
    </a-table>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ReloadOutlined } from '@ant-design/icons-vue'
import request from '../utils/request'

const loading = ref(false)
const devices = ref([])

const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 0,
  showSizeChanger: true,
  showQuickJumper: true,
  pageSizeOptions: ['10', '20', '50'],
})

const columns = [
  { title: 'ID', dataIndex: 'id', key: 'id', width: 80 },
  { title: '设备名称', dataIndex: 'name', key: 'name' },
  { title: '设备编号', dataIndex: 'sn', key: 'sn' },
  { title: '设备类型', dataIndex: 'type', key: 'type' },
  { title: '状态', dataIndex: 'status', key: 'status' },
  { title: '最近在线时间', dataIndex: 'lastOnlineTime', key: 'lastOnlineTime' },
  { title: '操作', key: 'action', width: 100 },
]

const fetchDevices = async (page = 0, size = 10) => {
  loading.value = true
  try {
    const res = await request.get('/api/devices', {
      params: { page, size },
    })
    // 兼容不同后端响应格式
    const data = res.data || res
    if (data) {
      devices.value = data.content || data.records || data.list || []
      pagination.total = data.totalElements || data.total || 0
      pagination.current = (data.number || page) + 1
    }
  } catch {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}

const handleTableChange = (pag) => {
  pagination.current = pag.current
  pagination.pageSize = pag.pageSize
  fetchDevices(pag.current - 1, pag.pageSize)
}

onMounted(() => {
  fetchDevices()
})
</script>

<style scoped>
.devices-page {
  padding: 0;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.page-header h2 {
  margin: 0;
  font-size: 18px;
}
</style>
