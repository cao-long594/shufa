package com.calligraphy.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.calligraphy.entity.CalligraphyWork;
import com.calligraphy.mapper.CalligraphyWorkMapper;
import org.springframework.stereotype.Service;
import cn.hutool.core.util.StrUtil;

import java.util.List;

@Service
public class CalligraphyWorkService extends ServiceImpl<CalligraphyWorkMapper, CalligraphyWork> {

    public List<CalligraphyWork> listByCondition(String style, String dynasty, String keyword) {
        LambdaQueryWrapper<CalligraphyWork> wrapper = new LambdaQueryWrapper<>();
        if (StrUtil.isNotBlank(style)) {
            wrapper.eq(CalligraphyWork::getStyle, style);
        }
        if (StrUtil.isNotBlank(dynasty)) {
            wrapper.eq(CalligraphyWork::getDynasty, dynasty);
        }
        if (StrUtil.isNotBlank(keyword)) {
            wrapper.and(w -> w.like(CalligraphyWork::getTitle, keyword)
                    .or().like(CalligraphyWork::getAuthor, keyword));
        }
        wrapper.orderByDesc(CalligraphyWork::getViewCount);
        return list(wrapper);
    }

    public Page<CalligraphyWork> pageList(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<CalligraphyWork> wrapper = new LambdaQueryWrapper<>();
        if (StrUtil.isNotBlank(keyword)) {
            wrapper.like(CalligraphyWork::getTitle, keyword)
                    .or().like(CalligraphyWork::getAuthor, keyword);
        }
        wrapper.orderByDesc(CalligraphyWork::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    public Page<CalligraphyWork> pageListWithDynasty(Integer pageNum, Integer pageSize, String keyword, String dynasty) {
        LambdaQueryWrapper<CalligraphyWork> wrapper = new LambdaQueryWrapper<>();
        if (StrUtil.isNotBlank(dynasty)) {
            wrapper.eq(CalligraphyWork::getDynasty, dynasty);
        }
        if (StrUtil.isNotBlank(keyword)) {
            wrapper.and(w -> w.like(CalligraphyWork::getTitle, keyword)
                    .or().like(CalligraphyWork::getAuthor, keyword));
        }
        wrapper.orderByDesc(CalligraphyWork::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    public List<CalligraphyWork> listByAuthor(String author) {
        return list(new LambdaQueryWrapper<CalligraphyWork>().eq(CalligraphyWork::getAuthor, author));
    }

    public void incrementViewCount(Integer id) {
        CalligraphyWork work = getById(id);
        if (work != null) {
            work.setViewCount(work.getViewCount() + 1);
            updateById(work);
        }
    }

    /**
     * 获取所有作品的收藏总数
     */
    public Long getTotalCollectCount() {
        return baseMapper.selectObjs(
            new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<CalligraphyWork>()
                .select("IFNULL(SUM(collect_count), 0)")
        ).stream().findFirst().map(obj -> ((Number) obj).longValue()).orElse(0L);
    }

    /**
     * 分页查询作品（支持筛选）
     */
    public Page<CalligraphyWork> pageListWithFilter(Integer pageNum, Integer pageSize, String keyword, String style, String dynasty) {
        LambdaQueryWrapper<CalligraphyWork> wrapper = new LambdaQueryWrapper<>();
        if (StrUtil.isNotBlank(style)) {
            wrapper.eq(CalligraphyWork::getStyle, style);
        }
        if (StrUtil.isNotBlank(dynasty)) {
            wrapper.eq(CalligraphyWork::getDynasty, dynasty);
        }
        if (StrUtil.isNotBlank(keyword)) {
            wrapper.and(w -> w.like(CalligraphyWork::getTitle, keyword)
                    .or().like(CalligraphyWork::getAuthor, keyword));
        }
        wrapper.orderByDesc(CalligraphyWork::getViewCount);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
