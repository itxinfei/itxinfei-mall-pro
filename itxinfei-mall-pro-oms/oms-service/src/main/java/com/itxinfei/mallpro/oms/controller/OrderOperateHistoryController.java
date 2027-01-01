package com.itxinfei.mallpro.oms.controller;

import java.util.Arrays;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.itxinfei.mallpro.oms.entity.OrderOperateHistory;
import com.itxinfei.mallpro.oms.service.OrderOperateHistoryService;

/**
 * 订单操作历史记录
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-30 10:17:57
 */

@RestController
@RequestMapping("oms/orderoperatehistory")
public class OrderOperateHistoryController {
    @Autowired
    private OrderOperateHistoryService orderOperateHistoryService;

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('oms:orderoperatehistory:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = orderOperateHistoryService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('oms:orderoperatehistory:info')")
    public Resp<OrderOperateHistory> info(@PathVariable("id") Long id){
		OrderOperateHistory orderOperateHistory = orderOperateHistoryService.getById(id);

        return Resp.ok(orderOperateHistory);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('oms:orderoperatehistory:save')")
    public Resp<Object> save(@RequestBody OrderOperateHistory orderOperateHistory){
		orderOperateHistoryService.save(orderOperateHistory);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('oms:orderoperatehistory:update')")
    public Resp<Object> update(@RequestBody OrderOperateHistory orderOperateHistory){
		orderOperateHistoryService.updateById(orderOperateHistory);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('oms:orderoperatehistory:delete')")
    public Resp<Object> delete(@RequestBody Long[] ids){
		orderOperateHistoryService.removeByIds(Arrays.asList(ids));

        return Resp.ok(null);
    }

}
