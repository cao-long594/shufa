package com.calligraphy.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("calligraphy_history")
public class CalligraphyHistory {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String dynasty;
    private String period;
    private String scripts;
    private String features;
    private String representatives;
    private Integer sort;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
