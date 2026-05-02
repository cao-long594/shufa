package com.calligraphy.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.calligraphy.common.Result;
import com.calligraphy.entity.CalligraphyWork;
import com.calligraphy.service.CalligraphyWorkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/work")
public class AdminWorkController {

    @Autowired
    private CalligraphyWorkService workService;

    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String dynasty) {
        Page<CalligraphyWork> page = workService.pageListWithDynasty(pageNum, pageSize, keyword, dynasty);
        Map<String, Object> data = new HashMap<>();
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
        return Result.success(work);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody CalligraphyWork work) {
        work.setCollectCount(0);
        work.setViewCount(0);
        workService.save(work);
        return Result.success("添加成功", null);
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody CalligraphyWork work) {
        workService.updateById(work);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        workService.removeById(id);
        return Result.success("删除成功", null);
    }
}
