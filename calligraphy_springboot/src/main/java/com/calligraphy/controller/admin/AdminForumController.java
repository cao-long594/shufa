package com.calligraphy.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.calligraphy.common.Result;
import com.calligraphy.entity.ForumCategory;
import com.calligraphy.entity.ForumComment;
import com.calligraphy.entity.ForumPost;
import com.calligraphy.service.ForumCategoryService;
import com.calligraphy.service.ForumCommentService;
import com.calligraphy.service.ForumPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/forum")
public class AdminForumController {

    @Autowired
    private ForumCategoryService categoryService;

    @Autowired
    private ForumPostService postService;

    @Autowired
    private ForumCommentService commentService;

    // ========== 分类管理 ==========
    @GetMapping("/category/list")
    public Result<?> categoryList() {
        return Result.success(categoryService.list());
    }

    @PostMapping("/category/add")
    public Result<?> addCategory(@RequestBody ForumCategory category) {
        category.setStatus(1);
        categoryService.save(category);
        return Result.success("添加成功", null);
    }

    @PutMapping("/category/update")
    public Result<?> updateCategory(@RequestBody ForumCategory category) {
        categoryService.updateById(category);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/category/delete/{id}")
    public Result<?> deleteCategory(@PathVariable Integer id) {
        categoryService.removeById(id);
        return Result.success("删除成功", null);
    }

    // ========== 帖子管理 ==========
    @GetMapping("/post/list")
    public Result<?> postList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {
        Page<ForumPost> page = postService.pageList(pageNum, pageSize, keyword);
        Map<String, Object> data = new HashMap<>();
        data.put("list", page.getRecords());
        data.put("total", page.getTotal());
        data.put("pageNum", page.getCurrent());
        data.put("pageSize", page.getSize());
        return Result.success(data);
    }

    @GetMapping("/post/detail/{id}")
    public Result<?> postDetail(@PathVariable Integer id) {
        ForumPost post = postService.getById(id);
        if (post == null) {
            return Result.error(404, "帖子不存在");
        }
        return Result.success(post);
    }

    @PutMapping("/post/update")
    public Result<?> updatePost(@RequestBody ForumPost post) {
        postService.updateById(post);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/post/delete/{id}")
    public Result<?> deletePost(@PathVariable Integer id) {
        postService.removeById(id);
        return Result.success("删除成功", null);
    }

    @PutMapping("/post/top/{id}")
    public Result<?> toggleTop(@PathVariable Integer id, @RequestParam Integer isTop) {
        ForumPost post = new ForumPost();
        post.setId(id);
        post.setIsTop(isTop);
        postService.updateById(post);
        return Result.success("操作成功", null);
    }

    @PutMapping("/post/hot/{id}")
    public Result<?> toggleHot(@PathVariable Integer id, @RequestParam Integer isHot) {
        ForumPost post = new ForumPost();
        post.setId(id);
        post.setIsHot(isHot);
        postService.updateById(post);
        return Result.success("操作成功", null);
    }

    // ========== 评论管理 ==========
    @GetMapping("/comment/list")
    public Result<?> commentList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer postId) {
        Page<ForumComment> page = commentService.pageList(pageNum, pageSize, postId);
        Map<String, Object> data = new HashMap<>();
        data.put("list", page.getRecords());
        data.put("total", page.getTotal());
        data.put("pageNum", page.getCurrent());
        data.put("pageSize", page.getSize());
        return Result.success(data);
    }

    @DeleteMapping("/comment/delete/{id}")
    public Result<?> deleteComment(@PathVariable Integer id) {
        commentService.removeById(id);
        return Result.success("删除成功", null);
    }
}
