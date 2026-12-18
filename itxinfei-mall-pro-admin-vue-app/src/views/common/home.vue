<template>
  <div class="mod-home">
    <h3>欢迎使用心飞商城管理后台</h3>
    <ul>
      <li>心飞商城管理后台基于 Vue 3 + Element Plus + Vite 构建，覆盖商品、订单、营销、会员、仓储与系统管理等电商运营能力。</li>
      <li>前后端分离，通过 token 进行数据交互，可独立部署</li>
      <li>主题定制，通过 scss 变量统一一站式定制</li>
      <li>动态菜单，通过菜单管理统一管理访问路由</li>
      <li>数据切换，通过 mock 配置对接口数据／mock 模拟数据进行切换</li>
      <li>发布时，可动态配置 CDN 静态资源／切换新旧版本</li>
    </ul>
    <h3>功能模块</h3>
    <ul>
      <li>商品中心：商品、分类、品牌、库存与规格管理</li>
      <li>交易中心：订单、售后、购物车与支付管理</li>
      <li>营销中心：优惠券、秒杀、拼团与促销活动</li>
      <li>会员中心：会员、积分、收货地址与评价管理</li>
      <li>仓储中心：库存、出入库与物流配送管理</li>
      <li>系统管理：用户、角色、菜单、字典与日志</li>
    </ul>
  </div>
</template>

<script>
  export default {
  }
</script>

<style>
  .mod-home {
    line-height: 1.5;
  }
</style>
