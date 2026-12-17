<template>
  <div
    class="site-wrapper"
    :class="{ 'site-sidebar--fold': sidebarFold }"
    v-loading.fullscreen.lock="loading"
    element-loading-text="拼命加载中">
    <template v-if="!loading">
      <main-navbar />
      <main-sidebar />
      <div class="site-content__wrapper" :style="{ 'min-height': documentClientHeight + 'px' }">
        <main-content v-if="!contentIsNeedRefresh" />
      </div>
    </template>
  </div>
</template>

<script>
  import MainNavbar from './main-navbar'
  import MainSidebar from './main-sidebar'
  import MainContent from './main-content'
  import { useCommonStore } from '@/store'
  import { useUserStore } from '@/store'
  export default {
    provide () {
      return {
        // 刷新（惰性取 store，保证 provide 在 created 之前解析也安全）
        refresh () {
          useCommonStore().updateContentIsNeedRefresh(true)
          this.$nextTick(() => {
            useCommonStore().updateContentIsNeedRefresh(false)
          })
        }
      }
    },
    data () {
      return {
        loading: true
      }
    },
    components: {
      MainNavbar,
      MainSidebar,
      MainContent
    },
    computed: {
      documentClientHeight: {
        get () { return useCommonStore().documentClientHeight },
        set (val) { useCommonStore().updateDocumentClientHeight(val) }
      },
      sidebarFold: {
        get () { return useCommonStore().sidebarFold }
      },
      contentIsNeedRefresh: {
        get () { return useCommonStore().contentIsNeedRefresh }
      },
      userId: {
        get () { return useUserStore().id },
        set (val) { useUserStore().id = val }
      },
      userName: {
        get () { return useUserStore().name },
        set (val) { useUserStore().name = val }
      }
    },
    created () {
      this.getUserInfo()
    },
    mounted () {
      this.resetDocumentClientHeight()
    },
    methods: {
      // 重置窗口可视高度
      resetDocumentClientHeight () {
        this.documentClientHeight = document.documentElement['clientHeight']
        window.onresize = () => {
          this.documentClientHeight = document.documentElement['clientHeight']
        }
      },
      // 获取当前管理员信息
      getUserInfo () {
        this.$http({
          url: this.$http.adornUrl('/sys/user/info'),
          method: 'get',
          params: this.$http.adornParams()
        }).then(({data}) => {
          if (data && data.code === 0) {
            this.loading = false
            this.userId = data.user.userId
            this.userName = data.user.username
          }
        })
      }
    }
  }
</script>
