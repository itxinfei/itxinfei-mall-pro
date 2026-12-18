/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-mall-pro
 * 描述：全站路由（Vue Router 5：createWebHashHistory，去掉 Vue.use；懒加载统一动态 import）
 */
import { createRouter, createWebHashHistory } from 'vue-router'
import Cookies from 'js-cookie'
import http from '@/utils/httpRequest'
import { isURL } from '@/utils/validate'
import { clearLoginInfo } from '@/utils'

// Vite 下 require 不可用，开发/生产统一走动态 import 懒加载
const _import = (file) => () => import('@/views/' + file + '.vue')

// 全局路由(无需嵌套上左右整体布局)
const globalRoutes = [
  { path: '/404', component: _import('common/404'), name: '404', meta: { title: '404未找到' } },
  { path: '/login', component: _import('common/login'), name: 'login', meta: { title: '登录' } }
]

// 主入口路由(需嵌套上左右整体布局)
const mainRoutes = {
  path: '/',
  component: _import('main'),
  name: 'main',
  redirect: { name: 'home' },
  meta: { title: '主入口整体布局' },
  children: [
    // 通过meta对象设置路由展示方式
    // 1. isTab: 是否通过tab展示内容, true: 是, false: 否
    // 2. iframeUrl: 是否通过iframe嵌套展示内容, '以http[s]://开头': 是, '': 否
    // 提示: 如需要通过iframe嵌套展示内容, 但不通过tab打开, 请自行创建组件使用iframe处理!
    { path: '/home', component: _import('common/home'), name: 'home', meta: { title: '首页' } },
    { path: '/theme', component: _import('common/theme'), name: 'theme', meta: { title: '主题' } },
    { path: '/demo-echarts', component: _import('demo/echarts'), name: 'demo-echarts', meta: { title: 'demo-echarts', isTab: true } },
    { path: '/demo-ueditor', component: _import('demo/ueditor'), name: 'demo-ueditor', meta: { title: 'demo-ueditor', isTab: true } },
    { path: '/product-attrupdate', component: _import('modules/product/attrupdate'), name: 'attr-update', meta: { title: '规格维护', isTab: true } }
  ],
  beforeEnter(to, from, next) {
    // Vue2 版读 Vue.cookie.get('token')，迁移后等价从 cookie 读取
    const tk = readToken()
    if (!tk || !/\S/.test(tk)) {
      clearLoginInfo()
      next({ name: 'login' })
    }
    next()
  }
}

function readToken () {
  return Cookies.get('token')
}

const router = createRouter({
  history: createWebHashHistory(),
  scrollBehavior: () => ({ y: 0 }),
  isAddDynamicMenuRoutes: false, // 是否已经添加动态(菜单)路由（自定义属性，兼容原代码读写）
  routes: globalRoutes.concat(mainRoutes)
})

router.beforeEach((to, from, next) => {
  // 添加动态(菜单)路由
  // 1. 已经添加 or 全局路由, 直接访问
  // 2. 获取菜单列表, 添加并保存本地存储
  if (router.options.isAddDynamicMenuRoutes || fnCurrentRouteType(to, globalRoutes) === 'global') {
    next()
  } else {
    http({
      url: http.adornUrl('/sys/menu/nav'),
      method: 'get',
      params: http.adornParams()
    }).then(({ data }) => {
      if (data && data.code === 0) {
        fnAddDynamicMenuRoutes(data.menuList)
        router.options.isAddDynamicMenuRoutes = true
        sessionStorage.setItem('menuList', JSON.stringify(data.menuList || '[]'))
        sessionStorage.setItem('permissions', JSON.stringify(data.permissions || '[]'))
        next({ ...to, replace: true })
      } else {
        sessionStorage.setItem('menuList', '[]')
        sessionStorage.setItem('permissions', '[]')
        next()
      }
    }).catch((e) => {
      console.log(`%c${e} 请求菜单列表和权限失败，跳转至登录页！！`, 'color:blue')
      router.push({ name: 'login' })
    })
  }
})

/**
 * 判断当前路由类型, global: 全局路由, main: 主入口路由
 * @param {*} route 当前路由
 */
function fnCurrentRouteType (route, globalRoutes = []) {
  var temp = []
  for (var i = 0; i < globalRoutes.length; i++) {
    if (route.path === globalRoutes[i].path) {
      return 'global'
    } else if (globalRoutes[i].children && globalRoutes[i].children.length >= 1) {
      temp = temp.concat(globalRoutes[i].children)
    }
  }
  return fnCurrentRouteType(route, temp) === 'global' ? 'global' : 'main'
}

/**
 * 添加动态(菜单)路由
 * @param {*} menuList 菜单列表
 */
function fnAddDynamicMenuRoutes (menuList = []) {
  var Dus = menuList.filter(item => item.isParent === true)
  Dus.forEach(item => {
    // 去除 routeName 重复项（同 Vue2 版逻辑）
    var Dus2 = item.children.filter(item => !router.options.routes.some(route => route.name === item.name))
    Dus2.forEach(item => {
      // 级联循环添加
      addDynamicMenuRoutes(item, item.name, 0)
    })
  })
}

/**
 * 循环添加动态(菜单)路由
 * @param {*} menuList 菜单列表
 * @param {*} parentId 父节点ID
 */
function addDynamicMenuRoutes (menuList = [], parentRouteNames = '', level = 0) {
  menuList.filter(item => item.isParent === false).forEach(item => {
    var temp = {}
    temp['path'] = item.path
    temp['component'] = _import(menu2path(item))
    temp['name'] = item.name
    temp['meta'] = {
      id: item.menuId,
      title: item.name,
      isDynamic: true,
      isTab: true,
      menuId: item.menuId,
      iframeUrl: item.iframeUrl || ''
    }
    if (parentRouteNames !== '') {
      temp['path'] = parentRouteNames + '/' + item.path
    }
    router.options.routes.push(temp)
    if (item.children && item.children.length >= 1) {
      addDynamicMenuRoutes(item.children, temp['path'], level + 1)
    }
  })
}

/**
 * 将菜单的 menuType 与组件路径映射（与原 itxinfei-mall-pro-admin-legacy 模板逻辑一致）
 * @param {*} item 菜单项
 */
function menu2path (item) {
  switch (item.menuType) {
    case 'M': return 'main-sidebar-sub-menu'
    case 'S': return item.component
    default: return item.component
  }
}

export default router
