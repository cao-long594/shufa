package com.calligraphy.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("calligrapher")
public class Calligrapher {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String dynasty;
    private String birthYear;
    private String deathYear;
    private String avatar;
    private String title;
    private String styles;
    private String introduction;
    private String achievements;
    private String quote;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
