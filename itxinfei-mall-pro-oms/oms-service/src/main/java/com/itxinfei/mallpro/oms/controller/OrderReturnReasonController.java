package com.itxinfei.mallpro.oms.controller;

import java.util.Arrays;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.itxinfei.mallpro.oms.entity.OrderReturnReason;
import com.itxinfei.mallpro.oms.service.OrderReturnReasonService;

/**
 * 退货原因
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-30 10:17:57
 */

@RestController
@RequestMapping("oms/orderreturnreason")
public class OrderReturnReasonController {
    @Autowired
    private OrderReturnReasonService orderReturnReasonService;

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('oms:orderreturnreason:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = orderReturnReasonService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('oms:orderreturnreason:info')")
    public Resp<OrderReturnReason> info(@PathVariable("id") Long id){
		OrderReturnReason orderReturnReason = orderReturnReasonService.getById(id);

        return Resp.ok(orderReturnReason);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('oms:orderreturnreason:save')")
    public Resp<Object> save(@RequestBody OrderReturnReason orderReturnReason){
		orderReturnReasonService.save(orderReturnReason);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('oms:orderreturnreason:update')")
    public Resp<Object> update(@RequestBody OrderReturnReason orderReturnReason){
		orderReturnReasonService.updateById(orderReturnReason);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('oms:orderreturnreason:delete')")
    public Resp<Object> delete(@RequestBody Long[] ids){
		orderReturnReasonService.removeByIds(Arrays.asList(ids));

        return Resp.ok(null);
    }

}
