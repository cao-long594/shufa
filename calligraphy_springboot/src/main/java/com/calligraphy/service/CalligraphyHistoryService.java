package com.calligraphy.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.calligraphy.entity.CalligraphyHistory;
import com.calligraphy.mapper.CalligraphyHistoryMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalligraphyHistoryService extends ServiceImpl<CalligraphyHistoryMapper, CalligraphyHistory> {

    public List<CalligraphyHistory> listAll() {
        return list(new LambdaQueryWrapper<CalligraphyHistory>().orderByAsc(CalligraphyHistory::getSort));
    }

    public Page<CalligraphyHistory> pageList(Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<CalligraphyHistory> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(CalligraphyHistory::getSort);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
