package com.wuwu.sys.bean;

import lombok.Data;

import java.util.Date;

/**
 * 系统用户实体对象
 */
@Data  //代替Getter和Setter方法
public class SysUser {

      private Integer id; //主键
      private String username; //账号
      private String password; //密码
      private String nickname; //昵称
      private Integer roleId; //角色编号
      private String rolename; //角色姓名
      private String img; //头像
      private Date createTime; //创建时间
      private  Boolean isAdmin;
}
