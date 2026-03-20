import { defineStore } from 'pinia'
import { ref } from 'vue'

export interface MenuItem {
  path: string
  name: string
  icon?: string
  children?: MenuItem[]
}

export const useMenuStore = defineStore('menu', () => {
  const isCollapsed = ref(false)

  const menus: MenuItem[] = [
    {
      path: '/dashboard',
      name: '工作台',
      icon: 'Odometer'
    },
    {
      path: '/user',
      name: '用户管理',
      icon: 'User',
      children: [
        { path: '/user/list', name: '用户列表' },
        { path: '/user/analysis', name: '用户分析' }
      ]
    },
    {
      path: '/question',
      name: '题目管理',
      icon: 'Document',
      children: [
        { path: '/question/list', name: '题目列表' },
        { path: '/question/create', name: '新建题目' },
        { path: '/question/review', name: '审核题目' }
      ]
    },
    {
      path: '/ad',
      name: '广告管理',
      icon: 'Promotion',
      children: [
        { path: '/ad/position', name: '广告位管理' },
        { path: '/ad/advertiser', name: '广告主管理' },
        { path: '/ad/list', name: '广告列表' },
        { path: '/ad/report', name: '广告报表' }
      ]
    },
    {
      path: '/spider',
      name: '爬虫管理',
      icon: 'Connection',
      children: [
        { path: '/spider/sources', name: '来源管理' },
        { path: '/spider/logs', name: '爬取日志' }
      ]
    }
  ]

  const toggleCollapse = () => {
    isCollapsed.value = !isCollapsed.value
  }

  return {
    isCollapsed,
    menus,
    toggleCollapse
  }
})
