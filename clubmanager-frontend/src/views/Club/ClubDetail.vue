<template>
  <div class="club-detail-container">
    <el-card v-loading="loading">
      <template #header>
        <div class="card-header">
          <span>社团详情</span>
          <el-button @click="$router.back()">返回</el-button>
        </div>
      </template>

      <el-descriptions v-if="clubDetail" :column="2" border>
        <el-descriptions-item label="社团名称">
          {{ clubDetail.clubName }}
        </el-descriptions-item>
        <el-descriptions-item label="社长">
          {{ clubDetail.presidentName }}
        </el-descriptions-item>
        <el-descriptions-item label="成立日期">
          {{ clubDetail.establishDate }}
        </el-descriptions-item>
        <el-descriptions-item label="成员数量">
          {{ clubDetail.memberCount }}
        </el-descriptions-item>
        <el-descriptions-item label="创建时间" :span="2">
          {{ clubDetail.createTime }}
        </el-descriptions-item>
        <el-descriptions-item label="社团简介" :span="2">
          {{ clubDetail.description || '暂无简介' }}
        </el-descriptions-item>
      </el-descriptions>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getClubDetail } from '@/api/club'

const route = useRoute()
const loading = ref(false)
const clubDetail = ref(null)

// 获取社团详情
const getDetail = async () => {
  loading.value = true
  try {
    const res = await getClubDetail(route.params.id)
    clubDetail.value = res.data
  } catch (error) {
    ElMessage.error('获取社团详情失败')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  getDetail()
})
</script>

<style scoped>
.club-detail-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
