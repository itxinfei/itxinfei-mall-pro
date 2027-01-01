package com.itxinfei.mallpro.search.service;

import cn.hutool.json.JSONUtil;
import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.FieldValue;
import co.elastic.clients.elasticsearch._types.aggregations.Aggregate;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import com.itxinfei.mallpro.core.exception.RRException;
import com.itxinfei.mallpro.search.entity.Goods;
import com.itxinfei.mallpro.search.vo.SearchParamVO;
import com.itxinfei.mallpro.search.vo.SearchResponseAttrVO;
import com.itxinfei.mallpro.search.vo.SearchResponseVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 商品搜索
 * <p>
 * Boot 4 起 Elasticsearch 使用官方 java client（co.elastic.clients），
 * 原 RestHighLevelClient 已下线，这里改为官方 client + 原生 DSL。
 *
 * @author itxinfei（心飞为你飞）
 */
@Service
public class SearchService {

    private static final String INDEX_NAME = "gmall";

    @Autowired
    private ElasticsearchClient elasticsearchClient;

    public SearchResponseVO search(SearchParamVO searchParamVO) throws IOException {
        String dsl = buildDsl(searchParamVO);
        if (dsl == null) {
            throw new RRException("请输入搜索关键字");
        }
        SearchResponse<Goods> response = elasticsearchClient.search(s -> s
                .index(INDEX_NAME)
                .withJson(new StringReader(dsl)), Goods.class);

        SearchResponseVO vo = fetchSearchResponseVO(response);
        vo.setPageSize(searchParamVO.getPageSize());
        vo.setPageNum(searchParamVO.getPageNum());
        return vo;
    }

    private SearchResponseVO fetchSearchResponseVO(SearchResponse<Goods> response) {
        SearchResponseVO vo = new SearchResponseVO();
        long total = response.hits().total() != null
                ? response.hits().total().value()
                : response.hits().hits().size();
        vo.setTotal(total);

        Map<String, Aggregate> aggs = response.aggregations() == null ? Map.of() : response.aggregations();

        // 品牌 / 分类
        vo.setBrand(buildAttr("品牌", aggs.get("brandIdAgg"), "brandNameAgg"));
        vo.setCatelog(buildAttr("分类", aggs.get("categoryIdAgg"), "categoryNameAgg"));

        // 商品列表（含高亮标题）
        List<Goods> products = new ArrayList<>();
        for (Hit<Goods> hit : response.hits().hits()) {
            Goods goods = hit.source();
            if (goods == null) {
                continue;
            }
            if (hit.highlight() != null) {
                List<String> highlight = hit.highlight().get("title");
                if (highlight != null && !highlight.isEmpty()) {
                    goods.setTitle(highlight.get(0));
                }
            }
            products.add(goods);
        }
        vo.setProducts(products);

        // 规格参数
        vo.setAttrs(buildAttrs(aggs.get("attrAgg")));
        return vo;
    }

    /** 解析「品牌 / 分类」两段 terms + 子 terms 聚合 */
    private SearchResponseAttrVO buildAttr(String label, Aggregate agg, String nameSubAgg) {
        SearchResponseAttrVO attr = new SearchResponseAttrVO();
        attr.setName(label);
        if (agg == null || !agg.isSterms()) {
            attr.setValue(List.of());
            return attr;
        }
        List<String> values = agg.sterms().buckets().array().stream().map(bucket -> {
            Map<String, String> map = new HashMap<>(2);
            map.put("id", fieldValueToString(bucket.key()));
            Aggregate nameAgg = bucket.aggregations().get(nameSubAgg);
            if (nameAgg != null && nameAgg.isSterms() && !nameAgg.sterms().buckets().array().isEmpty()) {
                map.put("name", fieldValueToString(nameAgg.sterms().buckets().array().get(0).key()));
            }
            return JSONUtil.toJsonStr(map);
        }).collect(Collectors.toList());
        attr.setValue(values);
        return attr;
    }

    /** 解析嵌套的规格参数聚合 attrAgg -> attrIdAgg -> (attrNameAgg, attrValueAgg) */
    private List<SearchResponseAttrVO> buildAttrs(Aggregate attrAgg) {
        if (attrAgg == null || !attrAgg.isNested()) {
            return List.of();
        }
        Aggregate attrIdAgg = attrAgg.nested().aggregations().get("attrIdAgg");
        if (attrIdAgg == null || !attrIdAgg.isLterms()) {
            return List.of();
        }
        return attrIdAgg.lterms().buckets().array().stream().map(bucket -> {
            SearchResponseAttrVO attrVO = new SearchResponseAttrVO();
            attrVO.setProductAttributeId(bucket.key());

            Aggregate nameAgg = bucket.aggregations().get("attrNameAgg");
            if (nameAgg != null && nameAgg.isSterms() && !nameAgg.sterms().buckets().array().isEmpty()) {
                attrVO.setName(fieldValueToString(nameAgg.sterms().buckets().array().get(0).key()));
            }
            Aggregate valueAgg = bucket.aggregations().get("attrValueAgg");
            if (valueAgg != null && valueAgg.isSterms()) {
                attrVO.setValue(valueAgg.sterms().buckets().array().stream()
                        .map(b -> fieldValueToString(b.key())).collect(Collectors.toList()));
            }
            return attrVO;
        }).collect(Collectors.toList());
    }

    private String fieldValueToString(FieldValue value) {
        if (value == null) {
            return null;
        }
        if (value.isString()) {
            return value.stringValue();
        }
        if (value.isLong()) {
            return String.valueOf(value.longValue());
        }
        if (value.isDouble()) {
            return String.valueOf(value.doubleValue());
        }
        if (value.isBoolean()) {
            return String.valueOf(value.booleanValue());
        }
        return value.toString();
    }

    /** 构建原生检索 DSL（详见 dsl.txt） */
    private String buildDsl(SearchParamVO p) {
        String keyword = p.getKeyword();
        if (StringUtils.isEmpty(keyword)) {
            return null;
        }

        StringBuilder filter = new StringBuilder();
        String[] brand = p.getBrand();
        if (brand != null && brand.length > 0) {
            filter.append(String.format("{\"terms\":{\"brandId\":[%s]}},", joinQuoted(brand)));
        }
        String[] catelog3 = p.getCatelog3();
        if (catelog3 != null && catelog3.length > 0) {
            filter.append(String.format("{\"terms\":{\"categoryId\":[%s]}},", joinQuoted(catelog3)));
        }
        String[] props = p.getProps();
        if (props != null) {
            for (String prop : props) {
                String[] split = StringUtils.split(prop, ":");
                if (split == null || split.length != 2) {
                    continue;
                }
                String[] attrValues = StringUtils.split(split[1], "-");
                filter.append(String.format(
                        "{\"nested\":{\"path\":\"attrs\",\"query\":{\"bool\":{\"must\":["
                                + "{\"term\":{\"attrs.attrId\":\"%s\"}},"
                                + "{\"terms\":{\"attrs.attrValue\":[%s]}}]}}}},",
                        split[0], joinQuoted(attrValues)));
            }
        }
        StringBuilder range = new StringBuilder();
        if (p.getPriceFrom() != null) {
            range.append("\"gte\":").append(p.getPriceFrom());
        }
        if (p.getPriceTo() != null) {
            if (range.length() > 0) {
                range.append(",");
            }
            range.append("\"lte\":").append(p.getPriceTo());
        }
        if (range.length() > 0) {
            filter.append(String.format("{\"range\":{\"price\":{%s}}},", range));
        }

        StringBuilder sort = new StringBuilder();
        String order = p.getOrder();
        if (StringUtils.isNotEmpty(order)) {
            String[] split = StringUtils.split(order, ":");
            if (split != null && split.length == 2) {
                String field = "1".equals(split[0]) ? "sale" : ("2".equals(split[0]) ? "price" : null);
                if (field != null) {
                    sort.append(String.format(",\"sort\":[{\"%s\":{\"order\":\"%s\"}}]",
                            field, "asc".equals(split[1]) ? "asc" : "desc"));
                }
            }
        }

        int from = (p.getPageNum() - 1) * p.getPageSize();
        return "{" +
                "\"from\":" + from + "," +
                "\"size\":" + p.getPageSize() + "," +
                "\"query\":{\"bool\":{" +
                "\"must\":[{\"match\":{\"title\":{\"query\":\"" + escapeJson(keyword) + "\",\"operator\":\"and\"}}}]," +
                "\"filter\":[" + trimTail(filter) + "]}}," +
                "\"highlight\":{\"fields\":{\"title\":{\"pre_tags\":[\"<em>\"],\"post_tags\":[\"</em>\"]}}}," +
                "\"_source\":[\"skuId\",\"pic\",\"title\",\"price\"]," +
                "\"aggs\":{" +
                "\"brandIdAgg\":{\"terms\":{\"field\":\"brandId\"},\"aggs\":{\"brandNameAgg\":{\"terms\":{\"field\":\"brandName\"}}}}," +
                "\"categoryIdAgg\":{\"terms\":{\"field\":\"categoryId\"},\"aggs\":{\"categoryNameAgg\":{\"terms\":{\"field\":\"categoryName\"}}}}," +
                "\"attrAgg\":{\"nested\":{\"path\":\"attrs\"},\"aggs\":{\"attrIdAgg\":{\"terms\":{\"field\":\"attrs.attrId\"},\"aggs\":{" +
                "\"attrNameAgg\":{\"terms\":{\"field\":\"attrs.attrName\"}}," +
                "\"attrValueAgg\":{\"terms\":{\"field\":\"attrs.attrValue\"}}}}}}" +
                "}" +
                sort +
                "}";
    }

    private String joinQuoted(String[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append("\"").append(escapeJson(arr[i])).append("\"");
        }
        return sb.toString();
    }

    private String trimTail(StringBuilder sb) {
        String s = sb.toString();
        return s.endsWith(",") ? s.substring(0, s.length() - 1) : s;
    }

    private String escapeJson(String s) {
        return s == null ? "" : s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}