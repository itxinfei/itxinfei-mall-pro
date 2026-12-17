<template>
  <el-form>
    <h2>布局设置</h2>
    <el-form-item label="导航条类型">
      <el-radio-group v-model="navbarLayoutType">
        <el-radio label="default" border>default</el-radio>
        <el-radio label="inverse" border>inverse</el-radio>
      </el-radio-group>
    </el-form-item>
    <el-form-item label="侧边栏皮肤">
      <el-radio-group v-model="sidebarLayoutSkin">
        <el-radio label="light" border>light</el-radio>
        <el-radio label="dark" border>dark</el-radio>
      </el-radio-group>
    </el-form-item>
  </el-form>
</template>

<script>
  import { useCommonStore } from '@/store'
  export default {
    computed: {
      navbarLayoutType: {
        get () { return useCommonStore().navbarLayoutType },
        set (val) { useCommonStore().updateNavbarLayoutType(val) }
      },
      sidebarLayoutSkin: {
        get () { return useCommonStore().sidebarLayoutSkin },
        set (val) { useCommonStore().updateSidebarLayoutSkin(val) }
      }
    }
  }
</script>

