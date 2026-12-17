/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-mall-pro
 * 描述：应用入口（Vue 3 + Vite 迁移版，原 Vue2 new Vue 挂载改为 createApp）
 */
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import App from '@/App.vue'
import router from '@/router'
import icons, { installIconSvg } from '@/icons' // api: http://www.iconfont.cn/
import '@/theme'
import '@/assets/scss/index.scss'
import httpRequest from '@/utils/httpRequest' // api: https://github.com/axios/axios
import { isAuth } from '@/utils'
import cloneDeep from 'lodash/cloneDeep'
import PubSub from 'pubsub-js'
import Cookies from 'js-cookie'

const app = createApp(App)
const pinia = createPinia()

app.use(pinia)
app.use(router)
app.use(ElementPlus)
installIconSvg(app) // 全局注册 icon-svg 组件

// 保存整站状态初始快照（clearLoginInfo 时还原；Pinia 未启用 strict，这里保留同款行为）
window.SITE_CONFIG['storeState'] = cloneDeep({
  common: JSON.parse(JSON.stringify(pinia.state.value.common)),
  user: JSON.parse(JSON.stringify(pinia.state.value.user))
})

// 挂载全局（原 Vue.prototype 迁移）
app.config.globalProperties.$http = httpRequest // ajax请求方法
app.config.globalProperties.isAuth = isAuth // 权限方法
app.config.globalProperties.PubSub = PubSub // 组件发布订阅消息
// vue-cookie → js-cookie，保持 $cookie.get/set/delete 三方法签名
app.config.globalProperties.$cookie = {
  get: (key) => Cookies.get(key),
  set: (key, value, options) => Cookies.set(key, value, options),
  delete: (key) => Cookies.remove(key)
}

// 非生产环境, 适配mockjs模拟数据（原 require('@/mock') 改动态 import，Vite 下 require 不可用）
if (process.env.NODE_ENV !== 'production') {
  import('@/mock').catch((e) => console.error('mock 加载失败', e))
}

app.mount('#app')
