package com.calligraphy.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.calligraphy.entity.ForumPost;
import com.calligraphy.entity.User;
import com.calligraphy.mapper.ForumPostMapper;
import com.calligraphy.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cn.hutool.core.util.StrUtil;

import java.util.List;

@Service
public class ForumPostService extends ServiceImpl<ForumPostMapper, ForumPost> {

    @Autowired
    private UserMapper userMapper;

    public List<ForumPost> listByCondition(String category, String keyword) {
        LambdaQueryWrapper<ForumPost> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ForumPost::getStatus, 1);
        if (StrUtil.isNotBlank(category)) {
            wrapper.eq(ForumPost::getCategory, category);
        }
        if (StrUtil.isNotBlank(keyword)) {
            wrapper.and(w -> w.like(ForumPost::getTitle, keyword)
                    .or().like(ForumPost::getContent, keyword));
        }
        wrapper.orderByDesc(ForumPost::getIsTop)
                .orderByDesc(ForumPost::getCreateTime);
        List<ForumPost> posts = list(wrapper);
        posts.forEach(this::fillAuthor);
        return posts;
    }

    public Page<ForumPost> pageList(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<ForumPost> wrapper = new LambdaQueryWrapper<>();
        if (StrUtil.isNotBlank(keyword)) {
            wrapper.like(ForumPost::getTitle, keyword);
        }
        wrapper.orderByDesc(ForumPost::getCreateTime);
        Page<ForumPost> page = page(new Page<>(pageNum, pageSize), wrapper);
        page.getRecords().forEach(this::fillAuthor);
        return page;
    }

    public ForumPost getDetailById(Integer id) {
        ForumPost post = getById(id);
        if (post != null) {
            post.setViewCount(post.getViewCount() + 1);
            updateById(post);
            fillAuthor(post);
        }
        return post;
    }

    private void fillAuthor(ForumPost post) {
        if (post.getUserId() != null) {
            User user = userMapper.selectById(post.getUserId());
            if (user != null) {
                User author = new User();
                author.setId(user.getId());
                author.setNickname(user.getNickname());
                author.setAvatar(user.getAvatar());
                post.setAuthor(author);
            }
        }
    }

    public void incrementCommentCount(Integer postId) {
        ForumPost post = getById(postId);
        if (post != null) {
            post.setCommentCount(post.getCommentCount() + 1);
            updateById(post);
        }
    }

    public void decrementCommentCount(Integer postId) {
        ForumPost post = getById(postId);
        if (post != null) {
            post.setCommentCount(Math.max(0, post.getCommentCount() - 1));
            updateById(post);
        }
    }
}
