package com.itxinfei.mallpro.ware.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.common.utils.PageUtils;
import com.itxinfei.mallpro.ware.entity.PurchaseDetailEntity;

import java.util.List;
import java.util.Map;

/**
 *
 *
 * @author itxinfei（心飞为你飞）
 * @email leifengyang@gmail.com
 * @date 2019-11-17 13:50:10
 */
public interface PurchaseDetailService extends IService<PurchaseDetailEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<PurchaseDetailEntity> listDetailByPurchaseId(Long id);

}

