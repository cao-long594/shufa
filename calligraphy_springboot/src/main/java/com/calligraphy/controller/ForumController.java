package com.calligraphy.controller;

import com.calligraphy.common.Result;
import com.calligraphy.entity.ForumComment;
import com.calligraphy.entity.ForumPost;
import com.calligraphy.service.ForumCategoryService;
import com.calligraphy.service.ForumCommentService;
import com.calligraphy.service.ForumPostService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/forum")
public class ForumController {

    @Autowired
    private ForumCategoryService categoryService;

    @Autowired
    private ForumPostService postService;

    @Autowired
    private ForumCommentService commentService;

    @GetMapping("/category/list")
    public Result<?> categoryList() {
        return Result.success(categoryService.listEnabled());
    }

    @GetMapping("/post/list")
    public Result<?> postList(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword) {
        return Result.success(postService.listByCondition(category, keyword));
    }

    @GetMapping("/post/detail/{id}")
    public Result<?> postDetail(@PathVariable Integer id) {
        ForumPost post = postService.getDetailById(id);
        if (post == null) {
            return Result.error(404, "帖子不存在");
        }
        return Result.success(post);
    }

    @PostMapping("/post/create")
    public Result<?> createPost(HttpServletRequest request, @RequestBody ForumPost post) {
        Integer userId = (Integer) request.getAttribute("userId");
        post.setUserId(userId);
        post.setViewCount(0);
        post.setLikeCount(0);
        post.setCommentCount(0);
        post.setIsTop(0);
        post.setIsHot(0);
        post.setStatus(1);
        postService.save(post);
        return Result.success("发帖成功", post);
    }

    @PostMapping("/post/like")
    public Result<?> likePost(@RequestBody LikeDTO dto) {
        ForumPost post = postService.getById(dto.getPostId());
        if (post == null) {
            return Result.error(404, "帖子不存在");
        }
        if (dto.getIsLike()) {
            post.setLikeCount(post.getLikeCount() + 1);
        } else {
            post.setLikeCount(Math.max(0, post.getLikeCount() - 1));
        }
        postService.updateById(post);
        return Result.success(dto.getIsLike() ? "点赞成功" : "已取消点赞",
                Map.of("likeCount", post.getLikeCount(), "isLiked", dto.getIsLike()));
    }

    @GetMapping("/comment/list/{postId}")
    public Result<?> commentList(@PathVariable Integer postId) {
        return Result.success(commentService.listByPostId(postId));
    }

    @PostMapping("/comment/add")
    public Result<?> addComment(HttpServletRequest request, @RequestBody CommentDTO dto) {
        Integer userId = (Integer) request.getAttribute("userId");
        ForumComment comment = new ForumComment();
        comment.setPostId(dto.getPostId());
        comment.setUserId(userId);
        comment.setContent(dto.getContent());
        comment.setLikeCount(0);
        comment.setStatus(1);
        commentService.save(comment);
        postService.incrementCommentCount(dto.getPostId());
        return Result.success("评论成功", comment);
    }

    @DeleteMapping("/comment/delete/{id}")
    public Result<?> deleteComment(HttpServletRequest request, @PathVariable Integer id) {
        Integer userId = (Integer) request.getAttribute("userId");
        ForumComment comment = commentService.getById(id);
        if (comment == null) {
            return Result.error(404, "评论不存在");
        }
        // 只能删除自己的评论
        if (!comment.getUserId().equals(userId)) {
            return Result.error(403, "无权删除他人评论");
        }
        commentService.removeById(id);
        // 减少帖子评论数
        postService.decrementCommentCount(comment.getPostId());
        return Result.success("删除成功", null);
    }

    @Data
    static class LikeDTO {
        private Integer postId;
        private Boolean isLike;
    }

    @Data
    static class CommentDTO {
        private Integer postId;
        private String content;
    }
}
