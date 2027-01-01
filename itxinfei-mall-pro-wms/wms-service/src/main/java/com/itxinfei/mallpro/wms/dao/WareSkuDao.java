package com.itxinfei.mallpro.wms.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.mallpro.wms.entity.WareSku;
import com.itxinfei.mallpro.wms.vo.SkuLockVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品库存
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-11 15:49:45
 */
@Mapper
public interface WareSkuDao extends BaseMapper<WareSku> {

	List<WareSku> checkStore(@Param("skuId") Long skuId, @Param("count") Integer count);

	Integer lockStore(@Param("id") Long id, @Param("count") Integer count);

	Integer unLockStore(@Param("id") Long id, @Param("count") Integer count);

	Integer minusStock(@Param("id") Long id, @Param("count") Integer count);
}
