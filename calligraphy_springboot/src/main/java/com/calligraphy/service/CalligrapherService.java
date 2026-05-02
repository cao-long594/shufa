package com.calligraphy.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.calligraphy.entity.Calligrapher;
import com.calligraphy.mapper.CalligrapherMapper;
import org.springframework.stereotype.Service;
import cn.hutool.core.util.StrUtil;

@Service
public class CalligrapherService extends ServiceImpl<CalligrapherMapper, Calligrapher> {

    public Page<Calligrapher> pageList(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Calligrapher> wrapper = new LambdaQueryWrapper<>();
        if (StrUtil.isNotBlank(keyword)) {
            wrapper.like(Calligrapher::getName, keyword)
                    .or().like(Calligrapher::getDynasty, keyword);
        }
        wrapper.orderByAsc(Calligrapher::getId);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
