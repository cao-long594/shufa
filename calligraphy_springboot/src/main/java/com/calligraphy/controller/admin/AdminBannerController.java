package com.calligraphy.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.calligraphy.common.Result;
import com.calligraphy.entity.Banner;
import com.calligraphy.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/banner")
public class AdminBannerController {

    @Autowired
    private BannerService bannerService;

    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Banner> page = bannerService.pageList(pageNum, pageSize);
        Map<String, Object> data = new HashMap<>();
        data.put("list", page.getRecords());
        data.put("total", page.getTotal());
        data.put("pageNum", page.getCurrent());
        data.put("pageSize", page.getSize());
        return Result.success(data);
    }

    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Integer id) {
        Banner banner = bannerService.getById(id);
        if (banner == null) {
            return Result.error(404, "轮播图不存在");
        }
        return Result.success(banner);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody Banner banner) {
        banner.setStatus(1);
        bannerService.save(banner);
        return Result.success("添加成功", null);
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody Banner banner) {
        bannerService.updateById(banner);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        bannerService.removeById(id);
        return Result.success("删除成功", null);
    }

    @PutMapping("/status/{id}")
    public Result<?> updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        Banner banner = new Banner();
        banner.setId(id);
        banner.setStatus(status);
        bannerService.updateById(banner);
        return Result.success("状态更新成功", null);
    }
}
