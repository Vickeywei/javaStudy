import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { Question, Category, QuizRecord, QuizStatistics } from '@/api/question'
import { getCategories, getQuestions, getQuestionById, type QuestionListParams } from '@/api/question'

export const useQuizStore = defineStore('quiz', () => {
  const categories = ref<Category[]>([])
  const questions = ref<Question[]>([])
  const currentQuestion = ref<Question | null>(null)
  const total = ref(0)
  const page = ref(1)
  const size = ref(10)
  const loading = ref(false)

  const fetchCategories = async () => {
    try {
      const data = await getCategories()
      categories.value = data
    } catch (e) {
      console.error('Failed to fetch categories:', e)
    }
  }

  const fetchQuestions = async (params: QuestionListParams = {}) => {
    loading.value = true
    try {
      const data = await getQuestions({
        page: params.page || page.value,
        size: params.size || size.value,
        categoryId: params.categoryId,
        difficulty: params.difficulty,
        type: params.type
      })
      questions.value = data.list
      total.value = data.total
      page.value = data.page
    } catch (e) {
      console.error('Failed to fetch questions:', e)
    } finally {
      loading.value = false
    }
  }

  const fetchQuestionById = async (id: number) => {
    loading.value = true
    try {
      const data = await getQuestionById(id)
      currentQuestion.value = data
    } catch (e) {
      console.error('Failed to fetch question:', e)
    } finally {
      loading.value = false
    }
  }

  const setPage = (newPage: number) => {
    page.value = newPage
  }

  return {
    categories,
    questions,
    currentQuestion,
    total,
    page,
    size,
    loading,
    fetchCategories,
    fetchQuestions,
    fetchQuestionById,
    setPage
  }
})
