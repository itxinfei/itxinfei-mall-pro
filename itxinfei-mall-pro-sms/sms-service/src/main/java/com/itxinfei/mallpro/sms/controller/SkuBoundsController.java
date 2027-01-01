package com.itxinfei.mallpro.sms.controller;

import java.util.Arrays;
import java.util.List;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.sms.dto.SkuSaleDTO;
import com.itxinfei.mallpro.sms.vo.SaleVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.itxinfei.mallpro.sms.entity.SkuBounds;
import com.itxinfei.mallpro.sms.service.SkuBoundsService;

/**
 * 商品sku积分设置
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */

@RestController
@RequestMapping("sms/skubounds")
public class SkuBoundsController {
    @Autowired
    private SkuBoundsService skuBoundsService;

	/**
	 * 根据skuId查询营销信息
	 */
	@GetMapping("{skuId}")
	public ResponseEntity<List<SaleVO>> querySaleBySkuId(@PathVariable("skuId") Long skuId) {
		return ResponseEntity.ok(skuBoundsService.querySaleBySkuId(skuId));
	}

	@PostMapping("/sku/sale/save")
	public Resp<Object> saveSkuSaleInfo(@RequestBody SkuSaleDTO skuSaleDTO){
		this.skuBoundsService.saveSkuSaleInfo(skuSaleDTO);

		return Resp.ok(null);
	}

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('sms:skubounds:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = skuBoundsService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('sms:skubounds:info')")
    public Resp<SkuBounds> info(@PathVariable("id") Long id){
		SkuBounds skuBounds = skuBoundsService.getById(id);

        return Resp.ok(skuBounds);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('sms:skubounds:save')")
    public Resp<Object> save(@RequestBody SkuBounds skuBounds){
		skuBoundsService.save(skuBounds);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('sms:skubounds:update')")
    public Resp<Object> update(@RequestBody SkuBounds skuBounds){
		skuBoundsService.updateById(skuBounds);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('sms:skubounds:delete')")
    public Resp<Object> delete(@RequestBody Long[] ids){
		skuBoundsService.removeByIds(Arrays.asList(ids));

        return Resp.ok(null);
    }

}
