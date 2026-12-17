package com.wuwu.sys.dao.impl;

import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.dao.IUserDao;
import com.wuwu.sys.utils.MyDbUtils;
import com.wuwu.sys.utils.PageUtils;
import com.wuwu.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 系统用户Dao的实现类
 */
public class UserDaoImpl implements IUserDao {

    @Override
    public List<SysUser> list(SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_user where  1 = 1";
        if(user.getRoleId() != null && user.getRoleId() > 0){
            //添加 查询的条件
            sql = sql + " and role_id = " + user.getRoleId();
        }
        try {
            //手动设置数据库字段属性映射
            List<SysUser> list = queryRunner.query(sql, new ResultSetHandler<List<SysUser>>() {
                //存储返回结果的容器
                @Override
                public List<SysUser> handle(ResultSet resultSet) throws SQLException {
                    List<SysUser> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        SysUser user = new SysUser();
                        user.setId(resultSet.getInt("id"));
                        user.setUsername(resultSet.getString("username"));
                        user.setPassword(resultSet.getString("password"));
                        user.setNickname(resultSet.getString("nickname"));
                        user.setRoleId(resultSet.getInt("role_id"));
                        user.setRolename(resultSet.getString("rolename"));
                        user.setImg(resultSet.getString("img"));
                        user.setCreateTime(resultSet.getDate("create_time"));
                        list.add(user); //把查询的记录封装到集合容器中

                    }
                    return list; //返回查询的结果
                }
            });
            return list;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    /**
     * 分页查询
     * 关键字查询
     * @param pageUtils  页数，前端传递过来从1开始
     * @return
     */
    @Override
    public List<SysUser> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_user limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //需要带条件查询
            sql = "select * from sys_user where username like '%"+pageUtils.getKey()+"%' or nickname like '%"+pageUtils.getKey()+"%' limit ?,?";
        }
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {

            //手动设置数据库字段属性映射
            List<SysUser> list = queryRunner.query(sql, new ResultSetHandler<List<SysUser>>() {
                //存储返回结果的容器
                @Override
                public List<SysUser> handle(ResultSet resultSet) throws SQLException {
                    List<SysUser> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        SysUser user = new SysUser();
                        user.setId(resultSet.getInt("id"));
                        user.setUsername(resultSet.getString("username"));
                        user.setPassword(resultSet.getString("password"));
                        user.setNickname(resultSet.getString("nickname"));
                        user.setRoleId(resultSet.getInt("role_id"));
                        user.setRolename(resultSet.getString("rolename"));
                        user.setImg(resultSet.getString("img"));
                        user.setCreateTime(resultSet.getDate("create_time"));
                        list.add(user); //把查询的记录封装到集合容器中

                    }
                    return list; //返回查询的结果
                }
            },startNo,pageUtils.getPageSize());
            return list;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    /**
     * 添加用户信息
     * @param user
     * @return
     */
    @Override
    public int save(SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into sys_user(username,password,nickname,img,role_id,rolename)values(?,?,?,?,?,?)";
        try {
            return queryRunner.update(sql,user.getUsername(),user.getPassword(),user.getNickname(),user.getImg(),user.getRoleId(),user.getRolename());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

    public int register(SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into sys_user(username,password,nickname,img,role_id,rolename)values(?,?,?,?,?,?)";
        try {
            return queryRunner.update(sql,user.getUsername(),user.getPassword(),user.getNickname(),user.getImg(),user.getRoleId(),user.getRolename());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

    @Override
    public SysUser findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_user where id = ?";
        try {
            //手动设置数据库字段属性映射
            SysUser user = queryRunner.query(sql, new ResultSetHandler<SysUser>() {
                //存储返回结果的容器
                @Override
                public SysUser handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    if (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        SysUser user = new SysUser();
                        user.setId(resultSet.getInt("id"));
                        user.setUsername(resultSet.getString("username"));
                        user.setPassword(resultSet.getString("password"));
                        user.setNickname(resultSet.getString("nickname"));
                        user.setRoleId(resultSet.getInt("role_id"));
                        user.setRolename(resultSet.getString("rolename"));
                        user.setImg(resultSet.getString("img"));
                        user.setCreateTime(resultSet.getDate("create_time"));
                        return  user;
                    }
                    return null; //返回查询的结果
                }
            },id);
            return user;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    /**
     * 更新用户数据
     * @param user
     * @return
     */
    @Override
    public int updateById(SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update sys_user set username = ?,password = ?,nickname = ?,img = ?,role_id = ?,rolename = ? where id = ?";
        try {
            return queryRunner.update(sql,user.getUsername(),user.getPassword(),user.getNickname(),user.getImg(),user.getRoleId(),user.getRolename(),user.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

    /**
     * 通过id删除用户
     * @param id
     * @return
     */
    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from sys_user where id =?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

    /**
     * 统计记录
     * 关键字查询之后的处理
     * @return
     */
    @Override
    public int count(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select count(1) from sys_user ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select count(1) from sys_user where username like '%"+pageUtils.getKey()+"%' or nickname like '%"+pageUtils.getKey()+"%'";
        }
        try {
            return queryRunner.query(sql, new ResultSetHandler<Integer>() {
                @Override
                public Integer handle(ResultSet resultSet) throws SQLException {
                    resultSet.next();
                    return resultSet.getInt(1);
                }
            });
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<SysUser> findByName(String userName) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_user where username = ?";
        try {
            //手动设置数据库字段属性映射
            return queryRunner.query(sql, new ResultSetHandler<List<SysUser>>() {
                //存储返回结果的容器
                @Override
                public List<SysUser> handle(ResultSet resultSet) throws SQLException {
                    List<SysUser> list = new ArrayList<>();
                    //存储返回结果的容器
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        SysUser user = new SysUser();
                        user.setId(resultSet.getInt("id"));
                        user.setUsername(resultSet.getString("username"));
                        user.setPassword(resultSet.getString("password"));
                        user.setNickname(resultSet.getString("nickname"));
                        user.setRoleId(resultSet.getInt("role_id"));
                        user.setRolename(resultSet.getString("rolename"));
                        user.setImg(resultSet.getString("img"));
                        user.setCreateTime(resultSet.getDate("create_time"));
                        list.add(user);
                    }
                    return list; //返回查询的结果
                }
            },userName);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    /**
     * 根据id修改用户密码
     * @param user
     * @return
     */
    @Override
    public int updPassword(SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update sys_user set password = ? where id = ?";
        try {
            return queryRunner.update(sql,user.getPassword(),user.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

    public static void main(String[] args) {
        //测试能否查询到数据库中的数据
        IUserDao dao = new UserDaoImpl();
    }
}
