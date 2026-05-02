package com.calligraphy.controller;

import com.calligraphy.common.Result;
import com.calligraphy.service.UserCollectService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/collect")
public class CollectController {

    @Autowired
    private UserCollectService collectService;

    @PostMapping("/toggle")
    public Result<?> toggleCollect(HttpServletRequest request, @RequestBody CollectDTO dto) {
        Integer userId = (Integer) request.getAttribute("userId");
        if (dto.getIsCollect()) {
            collectService.collect(userId, dto.getWorkId());
            return Result.success("收藏成功", Map.of("isCollect", true));
        } else {
            collectService.cancelCollect(userId, dto.getWorkId());
            return Result.success("已取消收藏", Map.of("isCollect", false));
        }
    }

    @GetMapping("/list")
    public Result<?> list(HttpServletRequest request) {
        Integer userId = (Integer) request.getAttribute("userId");
        return Result.success(collectService.getCollectList(userId));
    }

    @GetMapping("/check/{workId}")
    public Result<?> checkCollect(HttpServletRequest request, @PathVariable Integer workId) {
        Integer userId = (Integer) request.getAttribute("userId");
        boolean isCollected = collectService.isCollected(userId, workId);
        return Result.success(Map.of("isCollected", isCollected));
    }

    @Data
    static class CollectDTO {
        private Integer workId;
        private Boolean isCollect;
    }
}
