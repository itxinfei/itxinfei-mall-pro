/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-mall-pro
 * 描述：用户状态（setup 风格 Pinia），与原 Vuex user 模块对应
 */
import { ref } from 'vue'
import { defineStore } from 'pinia'

export default defineStore('user', () => {
  const id = ref(0)
  const name = ref('')

  function resetStore () {
    id.value = 0
    name.value = ''
  }

  return { id, name, resetStore }
})
