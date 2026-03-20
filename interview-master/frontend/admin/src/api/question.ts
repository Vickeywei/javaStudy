import request from './index'

export const getQuestions = (params?: {
  type?: string
  difficulty?: string
  status?: string
  category?: string
  page?: number
  pageSize?: number
}) => request.get('/questions', { params })

export const createQuestion = (data: any) => request.post('/questions', data)

export const updateQuestion = (id: number, data: any) => request.put(`/questions/${id}`, data)

export const deleteQuestion = (id: number) => request.delete(`/questions/${id}`)

export const getPendingQuestions = (params?: { page?: number; pageSize?: number }) => 
  request.get('/questions/pending', { params })

export const reviewQuestion = (id: number, status: 'approved' | 'rejected', reason?: string) =>
  request.put(`/questions/${id}/review`, { status, reason })
