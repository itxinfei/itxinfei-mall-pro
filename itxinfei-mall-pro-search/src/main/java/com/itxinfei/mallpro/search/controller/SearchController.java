package com.itxinfei.mallpro.search.controller;

import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.search.service.SearchService;
import com.itxinfei.mallpro.search.vo.SearchParamVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/14 20:36
 */
@RestController
@RequestMapping("search")
public class SearchController {
	@Autowired
	private SearchService searchService;

	@GetMapping
	public Resp search(SearchParamVO searchParamVO) throws IOException {
		searchService.search(searchParamVO);
		return Resp.ok(null);
	}
}
