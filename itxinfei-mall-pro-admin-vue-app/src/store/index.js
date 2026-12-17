/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-mall-pro
 * 描述：Pinia 入口（setup 风格），替代原 Vuex store；resetStore 语义保持不变
 */
import { createPinia } from 'pinia'
import useCommonStore from './modules/common'
import useUserStore from './modules/user'

export const pinia = createPinia()

export { useCommonStore, useUserStore }

export default pinia
