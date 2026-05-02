package com.calligraphy.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.calligraphy.entity.ForumComment;
import com.calligraphy.entity.ForumPost;
import com.calligraphy.entity.User;
import com.calligraphy.mapper.ForumCommentMapper;
import com.calligraphy.mapper.ForumPostMapper;
import com.calligraphy.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ForumCommentService extends ServiceImpl<ForumCommentMapper, ForumComment> {

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private ForumPostMapper postMapper;

    public List<ForumComment> listByPostId(Integer postId) {
        List<ForumComment> comments = list(new LambdaQueryWrapper<ForumComment>()
                .eq(ForumComment::getPostId, postId)
                .eq(ForumComment::getStatus, 1)
                .orderByAsc(ForumComment::getCreateTime));
        comments.forEach(this::fillAuthor);
        return comments;
    }

    public Page<ForumComment> pageList(Integer pageNum, Integer pageSize, Integer postId) {
        LambdaQueryWrapper<ForumComment> wrapper = new LambdaQueryWrapper<>();
        if (postId != null) {
            wrapper.eq(ForumComment::getPostId, postId);
        }
        wrapper.orderByDesc(ForumComment::getCreateTime);
        Page<ForumComment> page = page(new Page<>(pageNum, pageSize), wrapper);
        page.getRecords().forEach(comment -> {
            fillAuthor(comment);
            fillPostTitle(comment);
        });
        return page;
    }

    private void fillAuthor(ForumComment comment) {
        if (comment.getUserId() != null) {
            User user = userMapper.selectById(comment.getUserId());
            if (user != null) {
                User author = new User();
                author.setId(user.getId());
                author.setNickname(user.getNickname());
                author.setAvatar(user.getAvatar());
                comment.setAuthor(author);
            }
        }
    }
    
    private void fillPostTitle(ForumComment comment) {
        if (comment.getPostId() != null) {
            ForumPost post = postMapper.selectById(comment.getPostId());
            if (post != null) {
                comment.setPostTitle(post.getTitle());
            }
        }
    }
}
