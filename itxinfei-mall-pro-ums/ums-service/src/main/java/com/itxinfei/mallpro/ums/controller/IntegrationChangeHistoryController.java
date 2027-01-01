package com.itxinfei.mallpro.ums.controller;

import java.util.Arrays;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.itxinfei.mallpro.ums.entity.IntegrationChangeHistory;
import com.itxinfei.mallpro.ums.service.IntegrationChangeHistoryService;

/**
 * 积分变化历史记录
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */

@RestController
@RequestMapping("ums/integrationchangehistory")
public class IntegrationChangeHistoryController {
    @Autowired
    private IntegrationChangeHistoryService integrationChangeHistoryService;

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('ums:integrationchangehistory:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = integrationChangeHistoryService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('ums:integrationchangehistory:info')")
    public Resp<IntegrationChangeHistory> info(@PathVariable("id") Long id){
		IntegrationChangeHistory integrationChangeHistory = integrationChangeHistoryService.getById(id);

        return Resp.ok(integrationChangeHistory);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('ums:integrationchangehistory:save')")
    public Resp<Object> save(@RequestBody IntegrationChangeHistory integrationChangeHistory){
		integrationChangeHistoryService.save(integrationChangeHistory);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('ums:integrationchangehistory:update')")
    public Resp<Object> update(@RequestBody IntegrationChangeHistory integrationChangeHistory){
		integrationChangeHistoryService.updateById(integrationChangeHistory);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('ums:integrationchangehistory:delete')")
    public Resp<Object> delete(@RequestBody Long[] ids){
		integrationChangeHistoryService.removeByIds(Arrays.asList(ids));

        return Resp.ok(null);
    }

}
