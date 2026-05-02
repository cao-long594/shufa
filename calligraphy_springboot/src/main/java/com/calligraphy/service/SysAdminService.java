package com.calligraphy.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.calligraphy.entity.SysAdmin;
import com.calligraphy.mapper.SysAdminMapper;
import org.springframework.stereotype.Service;

@Service
public class SysAdminService extends ServiceImpl<SysAdminMapper, SysAdmin> {

    public SysAdmin login(String username, String password) {
        return getOne(new LambdaQueryWrapper<SysAdmin>()
                .eq(SysAdmin::getUsername, username)
                .eq(SysAdmin::getPassword, password)
                .eq(SysAdmin::getStatus, 1));
    }
}
