/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-mall-pro
 * 描述：通用状态（setup 风格 Pinia），state 字段与原 Vuex common 模块一一对应
 */
import { ref } from 'vue'
import { defineStore } from 'pinia'

export default defineStore('common', () => {
  // 页面文档可视高度(随窗口改变大小)
  const documentClientHeight = ref(0)
  // 导航条, 布局风格, defalut(默认) / inverse(反向)
  const navbarLayoutType = ref('default')
  // 侧边栏, 布局皮肤, light(浅色) / dark(黑色)
  const sidebarLayoutSkin = ref('dark')
  // 侧边栏, 折叠状态
  const sidebarFold = ref(false)
  // 侧边栏, 菜单
  const menuList = ref([])
  const menuActiveName = ref('')
  // 内容, 是否需要刷新
  const contentIsNeedRefresh = ref(false)
  // 主入口标签页
  const mainTabs = ref([])
  const mainTabsActiveName = ref('')

  // setter：等价原 Vuex mutations 各 update* 方法
  const updateDocumentClientHeight = (val) => { documentClientHeight.value = val }
  const updateNavbarLayoutType = (val) => { navbarLayoutType.value = val }
  const updateSidebarLayoutSkin = (val) => { sidebarLayoutSkin.value = val }
  const updateSidebarFold = (val) => { sidebarFold.value = val }
  const updateMenuList = (val) => { menuList.value = val }
  const updateMenuActiveName = (val) => { menuActiveName.value = val }
  const updateContentIsNeedRefresh = (val) => { contentIsNeedRefresh.value = val }
  const updateMainTabs = (val) => { mainTabs.value = val }
  const updateMainTabsActiveName = (val) => { mainTabsActiveName.value = val }

  // 重置状态（clearLoginInfo 时使用，与原 resetStore mutations 等价）
  function resetStore () {
    documentClientHeight.value = 0
    navbarLayoutType.value = 'default'
    sidebarLayoutSkin.value = 'dark'
    sidebarFold.value = false
    menuList.value = []
    menuActiveName.value = ''
    contentIsNeedRefresh.value = false
    mainTabs.value = []
    mainTabsActiveName.value = ''
  }

  return {
    documentClientHeight,
    navbarLayoutType,
    sidebarLayoutSkin,
    sidebarFold,
    menuList,
    menuActiveName,
    contentIsNeedRefresh,
    mainTabs,
    mainTabsActiveName,
    updateDocumentClientHeight,
    updateNavbarLayoutType,
    updateSidebarLayoutSkin,
    updateSidebarFold,
    updateMenuList,
    updateMenuActiveName,
    updateContentIsNeedRefresh,
    updateMainTabs,
    updateMainTabsActiveName,
    resetStore
  }
})
