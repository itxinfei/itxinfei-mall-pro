package com.itxinfei.mallpro.pms.vo;

import com.itxinfei.mallpro.pms.entity.ProductAttrValue;
import lombok.Data;

import java.util.List;

/**
 * 基本属性分组及组下的规格参数
 */
@Data
public class BaseGroupVO {

    private String name;//分组的名字
    private List<ProductAttrValue> attrs;
}