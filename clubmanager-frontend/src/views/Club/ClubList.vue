<template>
  <div class="club-list-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>社团列表</span>
          <el-input
            v-model="searchKeyword"
            placeholder="搜索社团名称"
            style="width: 300px;"
            clearable
            @change="handleSearch"
          >
            <template #prefix>
              <el-icon><Search /></el-icon>
            </template>
          </el-input>
        </div>
      </template>

      <el-table
        v-loading="loading"
        :data="clubList"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="clubId" label="ID" width="80" />
        <el-table-column prop="clubName" label="社团名称" min-width="150" />
        <el-table-column prop="description" label="简介" min-width="200" show-overflow-tooltip />
        <el-table-column prop="presidentName" label="社长" width="120" />
        <el-table-column prop="memberCount" label="成员数" width="100" />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="viewDetail(row.clubId)">
              查看详情
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :total="total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        style="margin-top: 20px; justify-content: flex-end;"
        @size-change="getList"
        @current-change="getList"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getClubList } from '@/api/club'

const router = useRouter()
const loading = ref(false)
const clubList = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const searchKeyword = ref('')

// 获取社团列表
const getList = async () => {
  loading.value = true
  try {
    const res = await getClubList({
      page: currentPage.value,
      size: pageSize.value,
      keyword: searchKeyword.value
    })
    clubList.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    ElMessage.error('获取社团列表失败')
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  currentPage.value = 1
  getList()
}

// 查看详情
const viewDetail = (id) => {
  router.push(`/club/${id}`)
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.club-list-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
