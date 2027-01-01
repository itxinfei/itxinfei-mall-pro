package com.itxinfei.mallpro.pms.controller;

import java.util.Arrays;
import java.util.List;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.pms.entity.ProductAttrValue;
import com.itxinfei.mallpro.pms.service.ProductAttrValueService;
import com.itxinfei.mallpro.pms.vo.BaseGroupVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * spu属性值
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@RestController
@RequestMapping("pms/productattrvalue")
public class ProductAttrValueController {
	@Autowired
	private ProductAttrValueService productAttrValueService;

	@GetMapping("{spuId}/{cateId}")
	public ResponseEntity<List<BaseGroupVO>> queryAttrGroups(@PathVariable("spuId") Long spuId, @PathVariable("cateId") Long cateId) {
		List<BaseGroupVO> baseGroupVOS = productAttrValueService.queryAttrGroups(spuId, cateId);
		return ResponseEntity.ok(baseGroupVOS);
	}

	@GetMapping("{spuId}")
	public Resp<List<ProductAttrValue>> querySearchAttrValueBySpuId(@PathVariable("spuId") Long spuId) {
		List<ProductAttrValue> productAttrValues = productAttrValueService.querySearchAttrValueBySpuId(spuId);
		return Resp.ok(productAttrValues);
	}

	/**
	 * 列表
	 */

	@GetMapping("/list")
	@PreAuthorize("hasAuthority('pms:productattrvalue:list')")
	public Resp<PageVo> list(QueryCondition queryCondition) {
		PageVo page = productAttrValueService.queryPage(queryCondition);

		return Resp.ok(page);
	}

	/**
	 * 信息
	 */

	@GetMapping("/info/{id}")
	@PreAuthorize("hasAuthority('pms:productattrvalue:info')")
	public Resp<ProductAttrValue> info(@PathVariable("id") Long id) {
		ProductAttrValue productAttrValue = productAttrValueService.getById(id);

		return Resp.ok(productAttrValue);
	}

	/**
	 * 保存
	 */

	@PostMapping("/save")
	@PreAuthorize("hasAuthority('pms:productattrvalue:save')")
	public Resp<Object> save(@RequestBody ProductAttrValue productAttrValue) {
		productAttrValueService.save(productAttrValue);

		return Resp.ok(null);
	}

	/**
	 * 修改
	 */

	@PostMapping("/update")
	@PreAuthorize("hasAuthority('pms:productattrvalue:update')")
	public Resp<Object> update(@RequestBody ProductAttrValue productAttrValue) {
		productAttrValueService.updateById(productAttrValue);

		return Resp.ok(null);
	}

	/**
	 * 删除
	 */

	@PostMapping("/delete")
	@PreAuthorize("hasAuthority('pms:productattrvalue:delete')")
	public Resp<Object> delete(@RequestBody Long[] ids) {
		productAttrValueService.removeByIds(Arrays.asList(ids));

		return Resp.ok(null);
	}

}
