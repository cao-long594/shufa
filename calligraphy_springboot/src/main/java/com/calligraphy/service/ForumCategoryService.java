package com.calligraphy.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.calligraphy.entity.ForumCategory;
import com.calligraphy.mapper.ForumCategoryMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ForumCategoryService extends ServiceImpl<ForumCategoryMapper, ForumCategory> {

    public List<ForumCategory> listEnabled() {
        return list(new LambdaQueryWrapper<ForumCategory>()
                .eq(ForumCategory::getStatus, 1)
                .orderByAsc(ForumCategory::getSort));
    }
}
