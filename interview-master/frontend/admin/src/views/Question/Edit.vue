<template>
  <div class="question-edit">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>编辑题目</span>
        </div>
      </template>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px" class="question-form">
        <el-form-item label="题目标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入题目标题" />
        </el-form-item>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="题目类型" prop="type">
              <el-select v-model="form.type" placeholder="请选择类型" style="width: 100%">
                <el-option label="选择题" value="choice" />
                <el-option label="编程题" value="coding" />
                <el-option label="简答题" value="short_answer" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="难度" prop="difficulty">
              <el-select v-model="form.difficulty" placeholder="请选择难度" style="width: 100%">
                <el-option label="简单" value="easy" />
                <el-option label="中等" value="medium" />
                <el-option label="困难" value="hard" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="分类" prop="category">
          <el-select v-model="form.category" placeholder="请选择分类" style="width: 100%">
            <el-option label="算法" value="algorithm" />
            <el-option label="数据结构" value="data_structure" />
            <el-option label="系统设计" value="system_design" />
            <el-option label="数据库" value="database" />
          </el-select>
        </el-form-item>

        <template v-if="form.type === 'choice'">
          <el-form-item label="选项">
            <div class="choice-options">
              <div v-for="(option, index) in form.options" :key="index" class="option-item">
                <span class="option-label">{{ String.fromCharCode(65 + index) }}.</span>
                <el-input v-model="option.text" placeholder="选项内容" style="flex: 1" />
                <el-checkbox v-model="option.isCorrect" @change="handleCorrectChange(index)">正确答案</el-checkbox>
              </div>
            </div>
          </el-form-item>
        </template>

        <template v-if="form.type === 'coding'">
          <el-form-item label="代码模板">
            <el-input v-model="form.codeTemplate" type="textarea" :rows="6" placeholder="请输入代码模板" />
          </el-form-item>
          <el-form-item label="支持语言">
            <el-checkbox-group v-model="form.supportedLanguages">
              <el-checkbox label="python">Python</el-checkbox>
              <el-checkbox label="javascript">JavaScript</el-checkbox>
              <el-checkbox label="java">Java</el-checkbox>
              <el-checkbox label="cpp">C++</el-checkbox>
              <el-checkbox label="go">Go</el-checkbox>
            </el-checkbox-group>
          </el-form-item>
        </template>

        <el-form-item label="题目内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="6" placeholder="请输入题目内容" />
        </el-form-item>

        <el-form-item label="答案解析" prop="explanation">
          <el-input v-model="form.explanation" type="textarea" :rows="4" placeholder="请输入答案解析" />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSubmit">保存</el-button>
          <el-button @click="handleCancel">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'

const router = useRouter()
const route = useRoute()
const formRef = ref<FormInstance>()

const form = reactive({
  title: '两数之和',
  type: 'choice',
  difficulty: 'easy',
  category: 'algorithm',
  content: '给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出和为目标值 target 的那两个整数，并返回它们的数组下标。',
  explanation: '可以使用哈希表来存储已遍历的数字和其下标，对于每个数字，检查 target - num 是否在哈希表中。',
  options: [
    { text: '使用双重循环', isCorrect: false },
    { text: '使用哈希表', isCorrect: true },
    { text: '先排序再查找', isCorrect: false },
    { text: '使用栈', isCorrect: false }
  ],
  codeTemplate: 'def two_sum(nums, target):\n    # 请实现你的代码\n    pass',
  supportedLanguages: ['python', 'javascript']
})

const rules: FormRules = {
  title: [{ required: true, message: '请输入题目标题', trigger: 'blur' }],
  type: [{ required: true, message: '请选择题目类型', trigger: 'change' }],
  difficulty: [{ required: true, message: '请选择难度', trigger: 'change' }],
  category: [{ required: true, message: '请选择分类', trigger: 'change' }],
  content: [{ required: true, message: '请输入题目内容', trigger: 'blur' }]
}

const handleCorrectChange = (index: number) => {
  form.options.forEach((opt, i) => {
    if (i !== index) opt.isCorrect = false
  })
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate((valid) => {
    if (!valid) return
    ElMessage.success('题目保存成功')
    router.push('/question/list')
  })
}

const handleCancel = () => {
  router.back()
}

onMounted(() => {
  // 实际项目中加载真实数据
  // const id = route.params.id
  // const { data } = await getQuestion(id)
  // Object.assign(form, data)
})
</script>

<style scoped>
.question-edit {
  height: 100%;
}

.card-header {
  font-size: 16px;
  font-weight: bold;
}

.question-form {
  max-width: 800px;
}

.choice-options {
  width: 100%;
}

.option-item {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
}

.option-label {
  width: 30px;
  font-weight: bold;
  color: #409EFF;
}
</style>
