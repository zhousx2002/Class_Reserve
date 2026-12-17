package com.wuwu.sys.dao.impl;

import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.bean.SysProclaim;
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
public class ProclaimDaoImpl implements IProclaimDao {
    @Override
    public List<SysProclaim> list(SysProclaim entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from proclaim ORDER BY id DESC";
        try {
            //手动设置数据库字段属性映射
            List<SysProclaim> list = queryRunner.query(sql, new ResultSetHandler<List<SysProclaim>>() {
                //存储返回结果的容器
                @Override
                public List<SysProclaim> handle(ResultSet resultSet) throws SQLException {
                    List<SysProclaim> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysProclaim entity = new SysProclaim();
                        entity.setId(resultSet.getInt("id"));
                        entity.setAnnouncement(resultSet.getString("announcement"));
                        entity.setTitle(resultSet.getString("title"));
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
    public List<SysProclaim> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from proclaim where 1 = 1 limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //需要带条件查询
            sql = "select * from proclaim where 1 = 1 announcement like '%"+pageUtils.getKey()+"%' limit ?,?";
        }
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {
            //手动设置数据库字段属性映射
            List<SysProclaim> list = queryRunner.query(sql, new ResultSetHandler<List<SysProclaim>>() {
                //存储返回结果的容器
                @Override
                public List<SysProclaim> handle(ResultSet resultSet) throws SQLException {
                    List<SysProclaim> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysProclaim entity = new SysProclaim();
                        entity.setId(resultSet.getInt("id"));
                        entity.setTitle(resultSet.getString("title"));
                        entity.setAnnouncement(resultSet.getString("announcement"));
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
    public int save(SysProclaim entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into proclaim(title,announcement) values(?,?)";
        try {
            return queryRunner.update(sql,entity.getTitle(),entity.getAnnouncement());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public SysProclaim findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from proclaim where id = ?";
        try {
            //手动设置数据库字段属性映射
            return queryRunner.query(sql, new ResultSetHandler<SysProclaim>() {
                //存储返回结果的容器
                @Override
                public SysProclaim handle(ResultSet resultSet) throws SQLException {
                    if (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        SysProclaim entity = new SysProclaim();
                        entity.setId(resultSet.getInt("id"));
                        entity.setTitle(resultSet.getString("title"));
                        entity.setAnnouncement(resultSet.getString("announcement"));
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
    public int updateById(SysProclaim entity) {
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from proclaim where id = ? ";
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
        String sql = "select count(1) from proclaim ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select count(1) from proclaim where announcement like '%"+pageUtils.getKey()+"%'";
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
