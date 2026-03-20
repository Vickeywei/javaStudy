import request from './index'

export interface QuizSubmitParams {
  questionId: number
  answer: string
  code?: string
}

export interface QuizResult {
  isCorrect: boolean
  correctAnswer: string
  explanation: string
  score: number
  explanationDetail?: string
}

export interface QuizRecord {
  id: number
  questionId: number
  questionTitle: string
  categoryName: string
  difficulty: string
  isCorrect: boolean
  answeredAt: string
  score: number
}

export interface QuizStatistics {
  totalAnswered: number
  correctCount: number
  wrongCount: number
  correctRate: number
  totalScore: number
  categoryStats: {
    categoryId: number
    categoryName: string
    correctRate: number
    total: number
  }[]
}

export interface RankingItem {
  rank: number
  userId: number
  username: string
  avatar?: string
  score: number
  correctRate: number
  totalAnswered: number
}

export interface FavoriteItem {
  id: number
  questionId: number
  questionTitle: string
  categoryName: string
  difficulty: string
  createdAt: string
}

export const submitQuiz = (data: QuizSubmitParams) => {
  return request.post<QuizResult>('/quiz/submit', data)
}

export const getQuizRecords = (params?: { page?: number; size?: number }) => {
  return request.get<{ list: QuizRecord[]; total: number }>('/quiz/records', { params })
}

export const getQuizStatistics = () => {
  return request.get<QuizStatistics>('/quiz/statistics')
}

export const getRankings = (params?: { type?: 'score' | 'correctRate'; page?: number; size?: number }) => {
  return request.get<{ list: RankingItem[]; total: number }>('/user/rankings', { params })
}

export const getFavorites = (params?: { page?: number; size?: number }) => {
  return request.get<{ list: FavoriteItem[]; total: number }>('/user/favorites', { params })
}

export const addFavorite = (questionId: number) => {
  return request.post('/user/favorites', { questionId })
}

export const removeFavorite = (questionId: number) => {
  return request.delete(`/user/favorites/${questionId}`)
}
