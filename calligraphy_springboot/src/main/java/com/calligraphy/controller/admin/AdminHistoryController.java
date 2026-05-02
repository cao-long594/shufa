package com.calligraphy.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.calligraphy.common.Result;
import com.calligraphy.entity.CalligraphyHistory;
import com.calligraphy.service.CalligraphyHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/history")
public class AdminHistoryController {

    @Autowired
    private CalligraphyHistoryService historyService;

    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<CalligraphyHistory> page = historyService.pageList(pageNum, pageSize);
        Map<String, Object> data = new HashMap<>();
        data.put("list", page.getRecords());
        data.put("total", page.getTotal());
        data.put("pageNum", page.getCurrent());
        data.put("pageSize", page.getSize());
        return Result.success(data);
    }

    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Integer id) {
        CalligraphyHistory history = historyService.getById(id);
        if (history == null) {
            return Result.error(404, "历史记录不存在");
        }
        return Result.success(history);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody CalligraphyHistory history) {
        historyService.save(history);
        return Result.success("添加成功", null);
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody CalligraphyHistory history) {
        historyService.updateById(history);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        historyService.removeById(id);
        return Result.success("删除成功", null);
    }
}
