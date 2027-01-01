package com.itxinfei.mallpro.product.service;

import com.itxinfei.mallpro.product.entity.SpuInfoDescEntity;
import com.itxinfei.mallpro.product.vo.SpuSaveVo;
import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.common.utils.PageUtils;
import com.itxinfei.mallpro.product.entity.SpuInfoEntity;

import java.util.Map;

/**
 * spu信息
 *
 * @author itxinfei（心飞为你飞）
 * @email leifengyang@gmail.com
 * @date 2019-10-01 21:08:49
 */
public interface SpuInfoService extends IService<SpuInfoEntity> {

    PageUtils queryPage(Map<String, Object> params);

    void saveSpuInfo(SpuSaveVo vo);

    void saveBaseSpuInfo(SpuInfoEntity infoEntity);

    PageUtils queryPageByCondition(Map<String, Object> params);

}

