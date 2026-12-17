package com.wuwu.basic.bean;

import lombok.Data;

import java.util.Date;

@Data
public class ApplicationRecord {
    private Integer id;
    private Integer cardid;
    private Integer classid;
    private String classname;
    private String img;
    private Date starttime;
    private Date endtime;
    private String stuname;
    private int userid;

}
