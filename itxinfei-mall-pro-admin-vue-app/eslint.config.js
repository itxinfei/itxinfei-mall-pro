/**
 * eslint 10 flat config —— Vue 2 → Vue 3 迁移配套（替换原 .eslintrc.js + .eslintignore）
 * 覆盖 .vue / .js，规则保持原 standard 风格的宽松度：只拦语法错误与 no-undef，
 * 不做风格约束，避免机械迁移被 lint 噪音淹没。
 */
import js from '@eslint/js'
import pluginVue from 'eslint-plugin-vue'

export default [
  {
    ignores: ['dist/**', 'node_modules/**', 'public/**', 'static/**']
  },
  js.configs.recommended,
  ...pluginVue.configs['flat/recommended'],
  {
    files: ['**/*.{js,vue}'],
    languageOptions: {
      ecmaVersion: 2022,
      sourceType: 'module',
      globals: {
        window: 'readonly',
        document: 'readonly',
        console: 'readonly',
        navigator: 'readonly',
        setTimeout: 'readonly',
        clearTimeout: 'readonly',
        setInterval: 'readonly',
        clearInterval: 'readonly',
        fetch: 'readonly'
      }
    },
    rules: {
      'no-console': 'off',
      'no-undef': 'error',
      'vue/multi-word-component-names': 'off',
      'vue/no-deprecated-filter': 'off',
      'vue/no-deprecated-slot-scope-attribute': 'off',
      'vue/no-deprecated-slot-attribute': 'off',
      'vue/no-deprecated-filter': 'off'
    }
  }
]
