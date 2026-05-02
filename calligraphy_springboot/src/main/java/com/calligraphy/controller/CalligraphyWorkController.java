package com.calligraphy.controller;

import com.calligraphy.common.Result;
import com.calligraphy.entity.CalligraphyWork;
import com.calligraphy.service.CalligraphyWorkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/work")
public class CalligraphyWorkController {

    @Autowired
    private CalligraphyWorkService workService;

    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(required = false) String style,
            @RequestParam(required = false) String dynasty,
            @RequestParam(required = false) String keyword) {
        return Result.success(workService.listByCondition(style, dynasty, keyword));
    }

    /**
     * 分页获取作品列表
     */
    @GetMapping("/page")
    public Result<?> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "8") Integer pageSize,
            @RequestParam(required = false) String style,
            @RequestParam(required = false) String dynasty,
            @RequestParam(required = false) String keyword) {
        var page = workService.pageListWithFilter(pageNum, pageSize, keyword, style, dynasty);
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("list", page.getRecords());
        data.put("total", page.getTotal());
        data.put("pageNum", page.getCurrent());
        data.put("pageSize", page.getSize());
        return Result.success(data);
    }

    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Integer id) {
        CalligraphyWork work = workService.getById(id);
        if (work == null) {
            return Result.error(404, "作品不存在");
        }
        workService.incrementViewCount(id);
        return Result.success(work);
    }
}
