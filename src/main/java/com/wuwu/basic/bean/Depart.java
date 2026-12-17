package com.wuwu.basic.bean;

import lombok.Data;

import java.util.Date;

/**
 * 院系实体
 */
@Data
public class Depart {
    private Integer id;
    private String name;
    private String notes;
    private Date createTime;
}
