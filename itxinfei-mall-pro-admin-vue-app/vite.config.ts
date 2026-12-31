import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'

// Vue 2 + webpack/gulp 时代产物迁移到 Vite：
// 1. 相对导入无扩展名（import X from './main-navbar'）——Vite 默认 extensions 不含 .vue，必须补上
// 2. process.env.NODE_ENV —— utils/httpRequest.js 与 router 仍在用，define 注入保持源码零改动
// 3. static/ → public/（Vite 原样复制），index.html 只引用 ./static/config/index.js 提供运行配置；
//    旧 webpack 插件目录（ueditor / echarts-3.8.5 / mock-min）已移除，mock 走 npm mockjs、echarts 走 npm echarts
export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    },
    // 兼容原模板的相对导入无扩展名写法
    extensions: ['.vue', '.mjs', '.js', '.mts', '.ts', '.jsx', '.tsx', '.json']
  },
  define: {
    'process.env.NODE_ENV': JSON.stringify(process.env.NODE_ENV || 'development')
  },
  css: {
    preprocessorOptions: {
      scss: {
        api: 'modern-compiler'
      }
    }
  },
  build: {
    outDir: 'dist',
    sourcemap: false
  }
})
