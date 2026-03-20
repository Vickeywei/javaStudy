import request from './index'

// 广告位
export const getAdPositions = (params?: { page?: number; pageSize?: number }) => 
  request.get('/ad/positions', { params })

export const createAdPosition = (data: { code: string; name: string; size: string; price: number }) =>
  request.post('/ad/positions', data)

// 广告主
export const getAdvertisers = (params?: { page?: number; pageSize?: number }) =>
  request.get('/advertisers', { params })

export const createAdvertiser = (data: { name: string; contact: string; phone: string }) =>
  request.post('/advertisers', data)

// 广告
export const getAds = (params?: { page?: number; pageSize?: number }) =>
  request.get('/ads', { params })

export const createAd = (data: any) => request.post('/ads', data)

export const updateAd = (id: number, data: any) => request.put(`/ads/${id}`, data)

export const deleteAd = (id: number) => request.delete(`/ads/${id}`)

// 报表
export const getAdReport = (params?: { startDate?: string; endDate?: string }) =>
  request.get('/ad/report', { params })
