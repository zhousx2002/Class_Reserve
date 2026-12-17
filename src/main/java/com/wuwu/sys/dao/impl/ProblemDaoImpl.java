package com.wuwu.sys.dao.impl;

import com.wuwu.sys.bean.SysProblem;
import com.wuwu.sys.dao.IProblemDao;
import com.wuwu.sys.dao.IProclaimDao;
import com.wuwu.sys.utils.MyDbUtils;
import com.wuwu.sys.utils.PageUtils;
import com.wuwu.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 系统用户Dao的实现类
 */
public class ProblemDaoImpl implements IProblemDao {
    @Override
    public List<SysProblem> list(SysProblem entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from problem ORDER BY id DESC";
        try {
            //手动设置数据库字段属性映射
            List<SysProblem> list = queryRunner.query(sql, new ResultSetHandler<List<SysProblem>>() {
                //存储返回结果的容器
                @Override
                public List<SysProblem> handle(ResultSet resultSet) throws SQLException {
                    List<SysProblem> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysProblem entity = new SysProblem();
                        entity.setId(resultSet.getInt("id"));
                        entity.setUsername(resultSet.getString("username"));
                        entity.setTitle(resultSet.getString("title"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setStatus(resultSet.getInt("status"));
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
    public List<SysProblem> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from problem where 1 = 1 limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //需要带条件查询
            sql = "select * from problem where 1 = 1 announcement like '%"+pageUtils.getKey()+"%' limit ?,?";
        }
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {
            //手动设置数据库字段属性映射
            List<SysProblem> list = queryRunner.query(sql, new ResultSetHandler<List<SysProblem>>() {
                //存储返回结果的容器
                @Override
                public List<SysProblem> handle(ResultSet resultSet) throws SQLException {
                    List<SysProblem> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysProblem entity = new SysProblem();
                        entity.setId(resultSet.getInt("id"));
                        entity.setUsername(resultSet.getString("username"));
                        entity.setTitle(resultSet.getString("title"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setStatus(resultSet.getInt("status"));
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

    @Override
    public int save(SysProblem entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into problem(username,title,status,notes) values(?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getUsername(),entity.getTitle(),entity.getStatus(),entity.getNotes());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public SysProblem findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from problem where id = ?";
        try {
            //手动设置数据库字段属性映射
            return queryRunner.query(sql, new ResultSetHandler<SysProblem>() {
                //存储返回结果的容器
                @Override
                public SysProblem handle(ResultSet resultSet) throws SQLException {
                    if (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysProblem entity = new SysProblem();
                        entity.setId(resultSet.getInt("id"));
                        entity.setUsername(resultSet.getString("username"));
                        entity.setTitle(resultSet.getString("title"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setStatus(resultSet.getInt("status"));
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
    public int updateById(SysProblem entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update problem set status = ? where id = ? ";
        try {
            return queryRunner.update(sql,entity.getStatus(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from problem where id = ? ";
        try {
            return queryRunner.update(sql, id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int count(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select count(1) from problem ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select count(1) from problem where announcement like '%"+pageUtils.getKey()+"%'";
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
}
