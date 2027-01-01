package com.itxinfei.mallpro.product.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.common.utils.PageUtils;
import com.itxinfei.mallpro.product.entity.BrandEntity;

import java.util.Map;

/**
 * 品牌
 *
 * @author itxinfei（心飞为你飞）
 * @email leifengyang@gmail.com
 * @date 2019-10-01 21:08:49
 */
public interface BrandService extends IService<BrandEntity> {

    PageUtils queryPage(Map<String, Object> params);

    void updateDetail(BrandEntity brand);

}

