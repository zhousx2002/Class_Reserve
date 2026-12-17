package com.wuwu.basic.bean;

import lombok.Data;

import java.util.Date;

@Data
public class ClassRoom {
    private Integer id;
    private String name;
    private String capacity;
    private String classtype;
    private String img;
    private String notes;
    private Integer state;
    private Integer typeId;
    private String typename;
    private Date createTime;
}
