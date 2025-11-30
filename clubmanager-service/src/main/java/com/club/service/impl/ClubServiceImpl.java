package com.club.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.club.common.constant.MessageConstants;
import com.club.common.constant.StatusConstants;
import com.club.common.exception.BusinessException;
import com.club.entity.Club;
import com.club.entity.User;
import com.club.mapper.ClubMapper;
import com.club.mapper.UserMapper;
import com.club.service.ClubService;
import com.club.service.dto.club.ClubCreateDTO;
import com.club.service.vo.ClubVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/**
 * 社团服务实现类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ClubServiceImpl implements ClubService {

    private final ClubMapper clubMapper;
    private final UserMapper userMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createClub(ClubCreateDTO dto) {
        // 验证社长存在
        User president = userMapper.selectById(dto.getPresidentId());
        if (president == null) {
            throw new BusinessException("社长用户不存在");
        }

        // 创建社团
        Club club = new Club();
        BeanUtils.copyProperties(dto, club);
        club.setMemberCount(0);
        club.setStatus(StatusConstants.USER_NORMAL);

        clubMapper.insert(club);
        log.info("创建社团成功: clubId={}, clubName={}", club.getId(), club.getClubName());
        return club.getId();
    }

    @Override
    public IPage<ClubVO> getClubList(int page, int size, String keyword) {
        Page<Club> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<Club> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Club::getClubName, keyword);
        }
        
        wrapper.orderByDesc(Club::getCreateTime);
        IPage<Club> clubPage = clubMapper.selectPage(pageParam, wrapper);

        // 转换为VO
        return clubPage.convert(this::convertToVO);
    }

    @Override
    public ClubVO getClubDetail(Long clubId) {
        Club club = clubMapper.selectById(clubId);
        if (club == null) {
            throw new BusinessException(MessageConstants.CLUB_NOT_FOUND);
        }
        return convertToVO(club);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteClub(Long clubId) {
        Club club = clubMapper.selectById(clubId);
        if (club == null) {
            throw new BusinessException(MessageConstants.CLUB_NOT_FOUND);
        }
        clubMapper.deleteById(clubId);
        log.info("删除社团成功: clubId={}", clubId);
    }

    /**
     * 转换为VO
     */
    private ClubVO convertToVO(Club club) {
        ClubVO vo = new ClubVO();
        BeanUtils.copyProperties(club, vo);
        vo.setClubId(club.getId());

        // 查询社长姓名
        if (club.getPresidentId() != null) {
            User president = userMapper.selectById(club.getPresidentId());
            if (president != null) {
                vo.setPresidentName(president.getNickname());
            }
        }

        return vo;
    }
}
