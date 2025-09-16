package com.example.ywr.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * 商品分类请求参数
 */
@Data
public class CategoryRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 分类ID
     */
    private Long id;

    /**
     * 分类名称
     */
    @NotBlank(message = "分类名称不能为空")
    private String name;

    /**
     * 分类描述
     */
    private String description;

    /**
     * 父分类ID
     */
    private Long parentId;

    /**
     * 分类层级
     */
    private Integer level = 1;

    /**
     * 排序
     */
    private Integer sort = 0;

    /**
     * 分类状态：0-禁用，1-启用
     */
    private Integer status = 1;
}