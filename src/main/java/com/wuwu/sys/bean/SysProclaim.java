package com.wuwu.sys.bean;

import lombok.Data;

import java.util.Date;

@Data
public class SysProclaim {
    private Integer id;
    private String title;
    private String announcement; //公告内容
    private Date createTime; //发布时间
}
