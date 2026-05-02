<template>
  <div class="search-filter">
    <div class="filter-content">
      <div class="search-box">
        <el-input
          v-model="keyword"
          placeholder="搜索书法作品或作者..."
          size="large"
          clearable
          @keyup.enter="handleSearch"
        >
          <template #prefix>
            <el-icon><Search /></el-icon>
          </template>
        </el-input>
        <el-button type="primary" class="search-btn" @click="handleSearch">
          搜索
        </el-button>
      </div>
      
      <div class="filter-tags">
        <div class="filter-group">
          <span class="filter-label">书体：</span>
          <el-radio-group v-model="selectedStyle" @change="handleFilter">
            <el-radio-button label="">全部</el-radio-button>
            <el-radio-button label="行书">行书</el-radio-button>
            <el-radio-button label="楷书">楷书</el-radio-button>
            <el-radio-button label="草书">草书</el-radio-button>
            <el-radio-button label="隶书">隶书</el-radio-button>
            <el-radio-button label="篆书">篆书</el-radio-button>
          </el-radio-group>
        </div>
        
        <div class="filter-group">
          <span class="filter-label">朝代：</span>
          <el-radio-group v-model="selectedDynasty" @change="handleFilter">
            <el-radio-button label="">全部</el-radio-button>
            <el-radio-button label="东晋">东晋</el-radio-button>
            <el-radio-button label="唐代">唐代</el-radio-button>
            <el-radio-button label="北宋">北宋</el-radio-button>
            <el-radio-button label="南宋">南宋</el-radio-button>
            <el-radio-button label="元代">元代</el-radio-button>
            <el-radio-button label="明代">明代</el-radio-button>
            <el-radio-button label="清代">清代</el-radio-button>
            <el-radio-button label="近现代">近现代</el-radio-button>
          </el-radio-group>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Search } from '@element-plus/icons-vue'

const emit = defineEmits(['search', 'filter'])

const keyword = ref('')
const selectedStyle = ref('')
const selectedDynasty = ref('')

const handleSearch = () => {
  emit('search', keyword.value)
}

const handleFilter = () => {
  emit('filter', {
    style: selectedStyle.value,
    dynasty: selectedDynasty.value
  })
}
</script>

<style scoped>
.search-filter {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 12px;
  padding: 24px;
  margin-bottom: 30px;
  box-shadow: 0 4px 16px rgba(139, 115, 85, 0.1);
}

.filter-content {
  max-width: 1000px;
  margin: 0 auto;
}

.search-box {
  display: flex;
  gap: 12px;
  margin-bottom: 24px;
}

.search-box :deep(.el-input) {
  flex: 1;
}

.search-box :deep(.el-input__wrapper) {
  background: #fff;
  border: 1px solid #d4c4a8;
  border-radius: 8px;
  font-family: 'ZCOOL XiaoWei', serif;
}

.search-box :deep(.el-input__wrapper:focus-within) {
  border-color: #8b7355;
  box-shadow: 0 0 0 2px rgba(139, 115, 85, 0.2);
}

.search-btn {
  background: linear-gradient(135deg, #8b7355 0%, #6b5344 100%);
  border: none;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  padding: 0 30px;
  border-radius: 8px;
}

.search-btn:hover {
  background: linear-gradient(135deg, #6b5344 0%, #4a3728 100%);
}

.filter-tags {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.filter-group {
  display: flex;
  align-items: center;
  gap: 12px;
}

.filter-label {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  color: #4a3728;
  min-width: 60px;
}

:deep(.el-radio-button__inner) {
  font-family: 'ZCOOL XiaoWei', serif;
  border-color: #d4c4a8;
  color: #6b5344;
}

:deep(.el-radio-button__original-radio:checked + .el-radio-button__inner) {
  background: linear-gradient(135deg, #8b7355 0%, #6b5344 100%);
  border-color: #6b5344;
  box-shadow: -1px 0 0 0 #6b5344;
}
</style>
