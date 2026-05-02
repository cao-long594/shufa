package com.calligraphy.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.calligraphy.common.Result;
import com.calligraphy.entity.Calligrapher;
import com.calligraphy.service.CalligrapherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/calligrapher")
public class AdminCalligrapherController {

    @Autowired
    private CalligrapherService calligrapherService;

    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {
        Page<Calligrapher> page = calligrapherService.pageList(pageNum, pageSize, keyword);
        Map<String, Object> data = new HashMap<>();
        data.put("list", page.getRecords());
        data.put("total", page.getTotal());
        data.put("pageNum", page.getCurrent());
        data.put("pageSize", page.getSize());
        return Result.success(data);
    }

    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Integer id) {
        Calligrapher calligrapher = calligrapherService.getById(id);
        if (calligrapher == null) {
            return Result.error(404, "书法家不存在");
        }
        return Result.success(calligrapher);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody Calligrapher calligrapher) {
        calligrapherService.save(calligrapher);
        return Result.success("添加成功", null);
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody Calligrapher calligrapher) {
        calligrapherService.updateById(calligrapher);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        calligrapherService.removeById(id);
        return Result.success("删除成功", null);
    }
}
