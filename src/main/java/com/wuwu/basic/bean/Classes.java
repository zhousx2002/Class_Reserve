package com.wuwu.basic.bean;

import lombok.Data;

import java.util.Date;

/**
 * 班级实体类
 */
@Data
public class Classes {
    private Integer id;
    private String name;
    private String notes;
    private Integer departId;
    private String departName;   //这是一个冗余字段
    private Date createTime;
}
