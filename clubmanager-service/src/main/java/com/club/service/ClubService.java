package com.club.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.club.service.dto.club.ClubCreateDTO;
import com.club.service.vo.ClubVO;

/**
 * 社团服务接口
 *
 * @author 开发团队
 * @date 2025-11-30
 */
public interface ClubService {

    /**
     * 创建社团
     *
     * @param dto 创建请求
     * @return 社团ID
     */
    Long createClub(ClubCreateDTO dto);

    /**
     * 分页查询社团列表
     *
     * @param page 页码
     * @param size 每页数量
     * @param keyword 关键词
     * @return 分页结果
     */
    IPage<ClubVO> getClubList(int page, int size, String keyword);

    /**
     * 获取社团详情
     *
     * @param clubId 社团ID
     * @return 社团信息
     */
    ClubVO getClubDetail(Long clubId);

    /**
     * 删除社团
     *
     * @param clubId 社团ID
     */
    void deleteClub(Long clubId);
}
