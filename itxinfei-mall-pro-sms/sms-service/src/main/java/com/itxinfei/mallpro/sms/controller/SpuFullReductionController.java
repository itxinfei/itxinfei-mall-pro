package com.itxinfei.mallpro.sms.controller;

import java.util.Arrays;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.itxinfei.mallpro.sms.entity.SpuFullReduction;
import com.itxinfei.mallpro.sms.service.SpuFullReductionService;

/**
 * 商品满减信息
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */

@RestController
@RequestMapping("sms/spufullreduction")
public class SpuFullReductionController {
    @Autowired
    private SpuFullReductionService spuFullReductionService;

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('sms:spufullreduction:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = spuFullReductionService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('sms:spufullreduction:info')")
    public Resp<SpuFullReduction> info(@PathVariable("id") Long id){
		SpuFullReduction spuFullReduction = spuFullReductionService.getById(id);

        return Resp.ok(spuFullReduction);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('sms:spufullreduction:save')")
    public Resp<Object> save(@RequestBody SpuFullReduction spuFullReduction){
		spuFullReductionService.save(spuFullReduction);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('sms:spufullreduction:update')")
    public Resp<Object> update(@RequestBody SpuFullReduction spuFullReduction){
		spuFullReductionService.updateById(spuFullReduction);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('sms:spufullreduction:delete')")
    public Resp<Object> delete(@RequestBody Long[] ids){
		spuFullReductionService.removeByIds(Arrays.asList(ids));

        return Resp.ok(null);
    }

}
