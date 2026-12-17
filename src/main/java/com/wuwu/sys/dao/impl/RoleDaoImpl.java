package com.wuwu.sys.dao.impl;

import com.wuwu.sys.bean.SysRole;
import com.wuwu.sys.bean.SysRoleMenu;
import com.wuwu.sys.dao.IRoleDao;
import com.wuwu.sys.utils.MyDbUtils;
import com.wuwu.sys.utils.PageUtils;
import com.wuwu.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleDaoImpl implements IRoleDao {
    /**
     * 角色查询
     * @param entity
     * @return
     */
    @Override
    public List<SysRole> list(SysRole entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_role where  1 = 1";

        if(entity != null){
            if(StringUtils.isNotEmpty(entity.getName())){
                sql += " and name = '"+entity.getName()+"'";
            }
        }
        try {
            //手动设置数据库字段属性映射
            List<SysRole> list = queryRunner.query(sql, new ResultSetHandler<List<SysRole>>() {
                //存储返回结果的容器
                @Override
                public List<SysRole> handle(ResultSet resultSet) throws SQLException {
                    List<SysRole> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        SysRole entity = new SysRole();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
                        list.add(entity); //把查询的记录封装到集合容器中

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
     * @param pageUtils 分页数据
     * @return
     */
    @Override
    public List<SysRole> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_role limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //需要带条件查询
            sql = "select * from sys_role where name like '%"+pageUtils.getKey()+"%' or notes like '%"+pageUtils.getKey()+"%' limit ?,?";
        }
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {
            //手动设置数据库字段属性映射
            List<SysRole> list = queryRunner.query(sql, new ResultSetHandler<List<SysRole>>() {
                //存储返回结果的容器
                @Override
                public List<SysRole> handle(ResultSet resultSet) throws SQLException {
                    List<SysRole> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        SysRole entity = new SysRole();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
                        list.add(entity); //把查询的记录封装到集合容器中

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
     * 保存
     * @param entity
     * @return
     */
    @Override
    public int save(SysRole entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into sys_role(name,notes) values(?,?)";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public SysRole findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_role where id = ?";
        try {
           return queryRunner.query(sql, new ResultSetHandler<SysRole>() {
                @Override
                public SysRole handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    if (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysRole entity = new SysRole();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
                        return entity;

                    }
                    return null;
                }
            },id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    /**
     * 更新
     * @param entity
     * @return
     */
    @Override
    public int updateById(SysRole entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update sys_role set name = ?,notes = ? where id = ?";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    /**
     * 删除角色
     * @param id
     * @return
     */
    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from sys_role where id = ?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    /**
     * 统计记录
     * 关键字查询之后的处理
     * @return
     */
    @Override
    public int count(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select count(1) from sys_role ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select count(1) from sys_role where name like '%"+pageUtils.getKey()+"%' or notes like '%"+pageUtils.getKey()+"%'";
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

    /**
     * 删除原有菜单
     * @param id
     */
    @Override
    public void deleteMenuByRoleId(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from sys_role_menu where role_id = ?";
        try {
            queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    /**
     * 重新分配菜单
     * @param roleId
     * @param menuId
     */
    @Override
    public void saveDispatcherMenu(int roleId, String menuId) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into sys_role_menu(role_id,menu_id) values(?,?)";
        try {
            queryRunner.update(sql,roleId,menuId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 在更新中查询已有菜单
     * @param roleId
     * @return
     */
    @Override
    public List<SysRoleMenu> queryByRoleId(int roleId) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_role_menu where role_id = ? ";
        try {
            //手动设置数据库字段属性映射
            List<SysRoleMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysRoleMenu>>() {
                //存储返回结果的容器
                @Override
                public List<SysRoleMenu> handle(ResultSet resultSet) throws SQLException {
                    List<SysRoleMenu> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        SysRoleMenu entity = new SysRoleMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setRoleId(resultSet.getInt("role_id"));
                        entity.setMenuId(resultSet.getInt("menu_id"));
                        list.add(entity); //把查询的记录封装到集合容器中

                    }
                    return list; //返回查询的结果
                }
            },roleId);
            return list;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }
}
