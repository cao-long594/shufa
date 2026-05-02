package com.calligraphy.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.calligraphy.entity.CalligraphyWork;
import com.calligraphy.entity.UserCollect;
import com.calligraphy.mapper.CalligraphyWorkMapper;
import com.calligraphy.mapper.UserCollectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserCollectService extends ServiceImpl<UserCollectMapper, UserCollect> {

    @Autowired
    private CalligraphyWorkMapper workMapper;

    public boolean isCollected(Integer userId, Integer workId) {
        return count(new LambdaQueryWrapper<UserCollect>()
                .eq(UserCollect::getUserId, userId)
                .eq(UserCollect::getWorkId, workId)) > 0;
    }

    @Transactional
    public void collect(Integer userId, Integer workId) {
        if (!isCollected(userId, workId)) {
            UserCollect collect = new UserCollect();
            collect.setUserId(userId);
            collect.setWorkId(workId);
            save(collect);
            // 更新作品收藏数
            CalligraphyWork work = workMapper.selectById(workId);
            if (work != null) {
                work.setCollectCount(work.getCollectCount() + 1);
                workMapper.updateById(work);
            }
        }
    }

    @Transactional
    public void cancelCollect(Integer userId, Integer workId) {
        remove(new LambdaQueryWrapper<UserCollect>()
                .eq(UserCollect::getUserId, userId)
                .eq(UserCollect::getWorkId, workId));
        // 更新作品收藏数
        CalligraphyWork work = workMapper.selectById(workId);
        if (work != null && work.getCollectCount() > 0) {
            work.setCollectCount(work.getCollectCount() - 1);
            workMapper.updateById(work);
        }
    }

    public List<CalligraphyWork> getCollectList(Integer userId) {
        List<UserCollect> collects = list(new LambdaQueryWrapper<UserCollect>()
                .eq(UserCollect::getUserId, userId)
                .orderByDesc(UserCollect::getCreateTime));
        List<Integer> workIds = collects.stream()
                .map(UserCollect::getWorkId)
                .collect(Collectors.toList());
        if (workIds.isEmpty()) {
            return List.of();
        }
        return workMapper.selectBatchIds(workIds);
    }
}
