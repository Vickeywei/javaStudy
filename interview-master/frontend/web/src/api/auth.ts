import request from './index'

export const login = (data: { username: string; password: string }) => 
  request.post('/auth/login', data)

export const register = (data: { username: string; password: string; email: string }) => 
  request.post('/auth/register', data)

export const getCurrentUser = () => 
  request.get('/auth/currentUser')
