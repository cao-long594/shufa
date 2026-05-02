package com.calligraphy.controller.admin;

import com.calligraphy.common.Result;
import com.calligraphy.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/api/admin/statistics")
public class AdminStatisticsController {

    @Autowired
    private UserService userService;

    @Autowired
    private CalligraphyWorkService workService;

    @Autowired
    private CalligrapherService calligrapherService;

    @Autowired
    private ForumPostService postService;

    @Autowired
    private ForumCommentService commentService;

    @Autowired
    private UserCollectService collectService;

    /**
     * 获取首页统计数据
     */
    @GetMapping("/dashboard")
    public Result<?> getDashboardStats() {
        Map<String, Object> data = new HashMap<>();
        
        // 基础统计
        data.put("userCount", userService.count());
        data.put("workCount", workService.count());
        data.put("calligrapherCount", calligrapherService.count());
        data.put("postCount", postService.count());
        data.put("commentCount", commentService.count());
        
        // 收藏总数：统计所有作品的collect_count总和
        Long totalCollectCount = workService.getTotalCollectCount();
        data.put("collectCount", totalCollectCount != null ? totalCollectCount : 0);
        
        return Result.success(data);
    }

    /**
     * 获取作品分类统计（按书体）
     */
    @GetMapping("/work/style")
    public Result<?> getWorkStyleStats() {
        List<Map<String, Object>> result = workService.getBaseMapper()
                .selectMaps(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.calligraphy.entity.CalligraphyWork>()
                        .select("style as name", "count(*) as value")
                        .groupBy("style"));
        return Result.success(result);
    }

    /**
     * 获取作品分类统计（按朝代）
     */
    @GetMapping("/work/dynasty")
    public Result<?> getWorkDynastyStats() {
        List<Map<String, Object>> result = workService.getBaseMapper()
                .selectMaps(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.calligraphy.entity.CalligraphyWork>()
                        .select("dynasty as name", "count(*) as value")
                        .groupBy("dynasty"));
        return Result.success(result);
    }

    /**
     * 获取热门作品排行（按浏览量）
     */
    @GetMapping("/work/hot")
    public Result<?> getHotWorks(@RequestParam(defaultValue = "10") Integer limit) {
        List<com.calligraphy.entity.CalligraphyWork> works = workService.getBaseMapper()
                .selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.calligraphy.entity.CalligraphyWork>()
                        .orderByDesc("view_count")
                        .last("limit " + limit));
        return Result.success(works);
    }

    /**
     * 获取最近7天用户注册趋势
     */
    @GetMapping("/user/trend")
    public Result<?> getUserTrend() {
        List<Map<String, Object>> result = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd");
        
        for (int i = 6; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            LocalDateTime startOfDay = date.atStartOfDay();
            LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();
            
            long count = userService.count(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.calligraphy.entity.User>()
                    .ge("create_time", startOfDay)
                    .lt("create_time", endOfDay));
            
            Map<String, Object> item = new HashMap<>();
            item.put("date", date.format(formatter));
            item.put("count", count);
            result.add(item);
        }
        
        return Result.success(result);
    }

    /**
     * 获取最近7天帖子发布趋势
     */
    @GetMapping("/post/trend")
    public Result<?> getPostTrend() {
        List<Map<String, Object>> result = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd");
        
        for (int i = 6; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            LocalDateTime startOfDay = date.atStartOfDay();
            LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();
            
            long count = postService.count(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.calligraphy.entity.ForumPost>()
                    .ge("create_time", startOfDay)
                    .lt("create_time", endOfDay));
            
            Map<String, Object> item = new HashMap<>();
            item.put("date", date.format(formatter));
            item.put("count", count);
            result.add(item);
        }
        
        return Result.success(result);
    }

    /**
     * 获取收藏排行榜
     */
    @GetMapping("/collect/rank")
    public Result<?> getCollectRank(@RequestParam(defaultValue = "10") Integer limit) {
        List<com.calligraphy.entity.CalligraphyWork> works = workService.getBaseMapper()
                .selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<com.calligraphy.entity.CalligraphyWork>()
                        .orderByDesc("collect_count")
                        .last("limit " + limit));
        return Result.success(works);
    }
}
