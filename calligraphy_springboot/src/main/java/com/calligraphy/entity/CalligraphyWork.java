package com.calligraphy.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("calligraphy_work")
public class CalligraphyWork {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String title;
    private String author;
    private Integer calligrapherId;
    private String dynasty;
    private String style;
    private String description;
    private String image;
    private String thumbnail;
    private String createYear;
    private Integer collectCount;
    private Integer viewCount;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
