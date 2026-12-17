package com.wuwu.basic.bean;

import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 教室分类
 */
@Data
public class ClassType {
    private Integer id;
    private String name;
    private String notes;
    private Date createTime;
    private List<ClassRoom> classRooms; //当前类型对应的教室信息

}
