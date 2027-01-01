package com.itxinfei.mallpro.search.repository;

import com.itxinfei.mallpro.search.entity.Goods;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/13 23:14
 */
public interface GoodsRepository extends ElasticsearchRepository<Goods,Long> {
}
