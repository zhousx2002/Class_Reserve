package com.wuwu.sys.bean;

import lombok.Data;

import java.util.Date;

@Data
public class SysProblem {
    private Integer id;
    private String username;
    private String title;
    private String notes;
    private Integer status;
    private Date createTime;

}
