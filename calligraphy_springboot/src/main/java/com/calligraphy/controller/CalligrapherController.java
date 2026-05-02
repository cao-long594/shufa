package com.calligraphy.controller;

import com.calligraphy.common.Result;
import com.calligraphy.entity.Calligrapher;
import com.calligraphy.entity.CalligraphyWork;
import com.calligraphy.service.CalligrapherService;
import com.calligraphy.service.CalligraphyWorkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/calligrapher")
public class CalligrapherController {

    @Autowired
    private CalligrapherService calligrapherService;

    @Autowired
    private CalligraphyWorkService workService;

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(calligrapherService.list());
    }

    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Integer id) {
        Calligrapher calligrapher = calligrapherService.getById(id);
        if (calligrapher == null) {
            return Result.error(404, "书法家不存在");
        }
        List<CalligraphyWork> works = workService.listByAuthor(calligrapher.getName());
        Map<String, Object> data = new HashMap<>();
        data.put("id", calligrapher.getId());
        data.put("name", calligrapher.getName());
        data.put("dynasty", calligrapher.getDynasty());
        data.put("birthYear", calligrapher.getBirthYear());
        data.put("deathYear", calligrapher.getDeathYear());
        data.put("avatar", calligrapher.getAvatar());
        data.put("title", calligrapher.getTitle());
        data.put("styles", calligrapher.getStyles() != null ? calligrapher.getStyles().split(",") : new String[0]);
        data.put("introduction", calligrapher.getIntroduction());
        data.put("achievements", calligrapher.getAchievements());
        data.put("quote", calligrapher.getQuote());
        data.put("works", works);
        return Result.success(data);
    }
}
