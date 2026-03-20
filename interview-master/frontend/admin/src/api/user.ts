import request from './index'

export const getUsers = (params?: { username?: string; email?: string; page?: number; pageSize?: number }) => 
  request.get('/users', { params })

export const updateUserStatus = (id: number, status: 'active' | 'disabled') => 
  request.put(`/users/${id}/status`, { status })
