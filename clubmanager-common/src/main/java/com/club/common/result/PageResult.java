package com.club.common.result;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 分页返回结果类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@Schema(description = "分页返回结果")
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 总记录数
     */
    @Schema(description = "总记录数")
    private Long total;

    /**
     * 总页数
     */
    @Schema(description = "总页数")
    private Long pages;

    /**
     * 当前页码
     */
    @Schema(description = "当前页码")
    private Long current;

    /**
     * 每页数量
     */
    @Schema(description = "每页数量")
    private Long size;

    /**
     * 数据列表
     */
    @Schema(description = "数据列表")
    private List<T> records;

    /**
     * 空构造方法
     */
    public PageResult() {
    }

    /**
     * 构造方法
     */
    public PageResult(Long total, Long pages, Long current, Long size, List<T> records) {
        this.total = total;
        this.pages = pages;
        this.current = current;
        this.size = size;
        this.records = records;
    }

    /**
     * 从MyBatis-Plus的IPage对象构建
     */
    public static <T> PageResult<T> build(IPage<T> page) {
        return new PageResult<>(
                page.getTotal(),
                page.getPages(),
                page.getCurrent(),
                page.getSize(),
                page.getRecords()
        );
    }

    /**
     * 从MyBatis-Plus的IPage对象构建（转换数据类型）
     */
    public static <T, R> PageResult<R> build(IPage<T> page, List<R> records) {
        return new PageResult<>(
                page.getTotal(),
                page.getPages(),
                page.getCurrent(),
                page.getSize(),
                records
        );
    }
}
