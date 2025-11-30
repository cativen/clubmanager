package com.club.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.club.entity.LogOperation;
import org.apache.ibatis.annotations.Mapper;

/**
 * 操作日志Mapper接口
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Mapper
public interface LogOperationMapper extends BaseMapper<LogOperation> {
}
