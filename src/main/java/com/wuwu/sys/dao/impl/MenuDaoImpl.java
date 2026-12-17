package com.wuwu.sys.dao.impl;

import com.wuwu.sys.bean.SysMenu;
import com.wuwu.sys.dao.IMenuDao;
import com.wuwu.sys.utils.MyDbUtils;
import com.wuwu.sys.utils.PageUtils;
import com.wuwu.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MenuDaoImpl implements IMenuDao {
    
    /**
     * 查询所有菜单信息
     * @param entity
     * @return
     */
    @Override
    public List<SysMenu> list(SysMenu entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_menu order by seq asc";
        try {
            //手动设置数据库字段属性映射
            List<SysMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysMenu>>() {
                //存储返回结果的容器
                @Override
                public List<SysMenu> handle(ResultSet resultSet) throws SQLException {
                    List<SysMenu> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysMenu entity = new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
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
    public List<SysMenu> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_menu where parent_id = -1 limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //需要带条件查询
            sql = "select * from sys_menu where parent_id = -1 name like '%"+pageUtils.getKey()+"%' limit ?,?";
        }
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {
            //手动设置数据库字段属性映射
            List<SysMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysMenu>>() {
                //存储返回结果的容器
                @Override
                public List<SysMenu> handle(ResultSet resultSet) throws SQLException {
                    List<SysMenu> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysMenu entity = new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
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
     * 菜单管理
     * @param entity
     * @return
     */
    @Override
    public int save(SysMenu entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into sys_menu(name,url,parent_id,seq) values(?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getUrl(),entity.getParentId(),entity.getSeq());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public SysMenu findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_menu where id = ?";
        try {
            //手动设置数据库字段属性映射
            return queryRunner.query(sql, new ResultSetHandler<SysMenu>() {
                //存储返回结果的容器
                @Override
                public SysMenu handle(ResultSet resultSet) throws SQLException {
                    if (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysMenu entity = new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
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

    @Override
    public int updateById(SysMenu entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update sys_menu set name = ?,url = ?,parent_id = ?,seq = ? where id = ? ";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getUrl(),entity.getParentId(),entity.getSeq(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from sys_menu where id = ? ";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int count(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select count(1) from sys_menu ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select count(1) from sys_menu where name like '%"+pageUtils.getKey()+"%' or notes like '%"+pageUtils.getKey()+"%'";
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
    public List<SysMenu> getAllParent() {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_menu where parent_id = -1";
        try {
            //手动设置数据库字段属性映射
            List<SysMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysMenu>>() {
                //存储返回结果的容器
                @Override
                public List<SysMenu> handle(ResultSet resultSet) throws SQLException {
                    List<SysMenu> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysMenu entity = new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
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
     * 查询菜单有没有被分配给用户
     * @param id
     * @return
     */
    @Override
    public boolean isDispatcher(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select count(1) from sys_role_menu where menu_id = ?";
        try {
            return queryRunner.query(sql, new ResultSetHandler<Boolean>() {
                @Override
                public Boolean handle(ResultSet resultSet) throws SQLException {
                    resultSet.next();
                    int count = resultSet.getInt(1);
                    return count > 0 ?true:false;
                }
            },id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean haveSubMenu(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select count(1) from sys_menu where parent_id = ?";
        try {
            return queryRunner.query(sql, new ResultSetHandler<Boolean>() {
                @Override
                public Boolean handle(ResultSet resultSet) throws SQLException {
                    resultSet.next();
                    int count = resultSet.getInt(1);
                    return count > 0 ?true:false;
                }
            },id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return false;
    }

    @Override
    public List<SysMenu> findByRoleId(Integer roleId) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from sys_menu where id in ( select menu_id from sys_role_menu where role_id = ?) order by seq asc";
        try {
            //手动设置数据库字段属性映射
            List<SysMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysMenu>>() {
                //存储返回结果的容器
                @Override
                public List<SysMenu> handle(ResultSet resultSet) throws SQLException {
                    List<SysMenu> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysMenu entity = new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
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
