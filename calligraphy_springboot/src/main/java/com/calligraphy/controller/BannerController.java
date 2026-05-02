package com.calligraphy.controller;

import com.calligraphy.common.Result;
import com.calligraphy.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/banner")
public class BannerController {

    @Autowired
    private BannerService bannerService;

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(bannerService.listEnabled());
    }
}
