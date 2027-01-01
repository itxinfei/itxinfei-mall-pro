package com.itxinfei.mallpro.sms.controller;

import java.util.Arrays;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.itxinfei.mallpro.sms.entity.SpuLadder;
import com.itxinfei.mallpro.sms.service.SpuLadderService;

/**
 * 商品阶梯价格
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */

@RestController
@RequestMapping("sms/spuladder")
public class SpuLadderController {
    @Autowired
    private SpuLadderService spuLadderService;

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('sms:spuladder:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = spuLadderService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('sms:spuladder:info')")
    public Resp<SpuLadder> info(@PathVariable("id") Long id){
		SpuLadder spuLadder = spuLadderService.getById(id);

        return Resp.ok(spuLadder);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('sms:spuladder:save')")
    public Resp<Object> save(@RequestBody SpuLadder spuLadder){
		spuLadderService.save(spuLadder);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('sms:spuladder:update')")
    public Resp<Object> update(@RequestBody SpuLadder spuLadder){
		spuLadderService.updateById(spuLadder);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('sms:spuladder:delete')")
    public Resp<Object> delete(@RequestBody Long[] ids){
		spuLadderService.removeByIds(Arrays.asList(ids));

        return Resp.ok(null);
    }

}
