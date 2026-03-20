import request from './index'

export const getSummary = () => request.get('/dashboard/summary')
export const getUsers = (params: any) => request.get('/users', { params })
export const updateUserStatus = (id: number, status: number) => request.put(`/users/${id}/status`, null, { params: { status } })
export const getQuestions = (params: any) => request.get('/questions', { params })
export const createQuestion = (data: any) => request.post('/questions', data)
export const reviewQuestion = (id: number, status: number) => request.put(`/questions/${id}/review`, null, { params: { status } })
export const getAds = (params: any) => request.get('/ads', { params })
export const createAd = (data: any) => request.post('/ads', data)
export const getPositions = () => request.get('/ad/positions')
export const createPosition = (data: any) => request.post('/ad/positions', data)
