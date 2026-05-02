package com.calligraphy.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_collect")
public class UserCollect {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer userId;
    private Integer workId;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
