package com.club.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.club.entity.ClubMember;
import org.apache.ibatis.annotations.Mapper;

/**
 * 社团成员Mapper接口
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Mapper
public interface ClubMemberMapper extends BaseMapper<ClubMember> {
}
