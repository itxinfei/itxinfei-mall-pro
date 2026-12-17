/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-mall-pro
 * 描述：字体图标（SVG Sprite）；原 webpack require.context 迁移为 import.meta.glob
 */
import IconSvg from '@/components/icon-svg'

const svgModules = import.meta.glob('./svg/*.svg', { query: '?raw', import: 'default', eager: true })
const iconList = Object.values(svgModules)

export default {
  // 获取图标icon-(*).svg名称列表, 例如[shouye, xitong, zhedie, ...]
  getNameList () {
    return iconList.map(item => item.default ? item.default.id.replace('icon-', '') : String(item).replace('icon-', ''))
  }
}

// 注入 sprite：vue3 模板里直接 <use xlink:href="#icon-xxx">，组件保持原名注册
export function installIconSvg (app) {
  app.component('IconSvg', IconSvg)
}

// 把 raw svg 改写成 <symbol> 注入隐藏容器（替代 svg-sprite-loader）
// 图标组件仍以 <use xlink:href="#icon-xxx"> 引用，渲染路径不变
function injectSvgSprite () {
  const holder = document.createElement('div')
  holder.style.display = 'none'
  holder.setAttribute('aria-hidden', 'true')
  holder.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg">' +
    iconList.map((svgText) => {
      const text = typeof svgText === 'string' ? svgText : (svgText.default || '')
      const idMatch = text.match(/id="(icon-[^"]+)"/)
      if (!idMatch) return ''
      // <svg ...id="icon-x">content</svg> → <symbol id="icon-x">content</symbol>
      return text.replace(/^<svg[^>]*>/, '<symbol id="' + idMatch[1] + '">').replace(/<\/svg>\s*$/, '</symbol>')
    }).join('') +
    '</svg>'
  document.body.appendChild(holder)
}
injectSvgSprite()
