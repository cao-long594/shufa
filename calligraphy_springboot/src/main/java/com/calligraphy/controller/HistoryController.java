package com.calligraphy.controller;

import com.calligraphy.common.Result;
import com.calligraphy.service.CalligraphyHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/history")
public class HistoryController {

    @Autowired
    private CalligraphyHistoryService historyService;

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(historyService.listAll());
    }
}
