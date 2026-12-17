package com.wuwu.basic.bean;

import lombok.Data;

import java.util.Date;
@Data
public class Student {
    private int id; //
    private int account; //账号ID
    private String stuno; //学号
    private String name; //姓名
    private int age; //年龄
    private String gender; //性别
    private String email; //邮箱
    private String img; //头像
    private String talephone; //手机号码
    private int classid; //班级编号
    private int departId; //部门编号
    private String classname; //班级名称
    private String departname; //院系名称
//    private Date createtime; //创建时间
}
