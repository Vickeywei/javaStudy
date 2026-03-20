import request from './index'

export const getCategories = () => 
  request.get('/categories')

export const getQuestions = (params: any) => 
  request.get('/questions', { params })

export const getQuestionDetail = async (id: number) => {
  const res = await request.get(`/questions/${id}`)
  const detail = res.data?.question
    ? { ...res.data.question, options: res.data.options || [] }
    : res.data

  return {
    ...res,
    data: detail
  }
}

export const getRandomQuestion = () => 
  request.get('/questions/random')

export const submitAnswer = (data: { questionId: number; answer: string; code?: string }) => 
  request.post('/quiz/submit', data)

export const getRecords = (params: any) => 
  request.get('/quiz/records', { params })

export const getStatistics = () => 
  request.get('/quiz/statistics')

export const getFavorites = () => 
  request.get('/user/favorites')

export const addFavorite = (questionId: number) => 
  request.post('/user/favorites', { questionId })

export const getRankings = (params: any) => 
  request.get('/user/rankings', { params })

export const submitQuestion = (data: any) => 
  request.post('/user/submissions', data)
