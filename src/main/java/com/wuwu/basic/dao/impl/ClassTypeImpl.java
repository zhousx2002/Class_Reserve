package com.wuwu.basic.dao.impl;

import com.wuwu.basic.bean.ClassType;
import com.wuwu.basic.bean.ClassType;
import com.wuwu.basic.bean.Depart;
import com.wuwu.basic.bean.Student;
import com.wuwu.basic.dao.IClassTypeDao;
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

public class ClassTypeImpl implements IClassTypeDao {
    @Override
    public List<ClassType> listPage(PageUtils pageUtils) {
//        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
//        String sql = "select * from t_class_type limit ?,?";
//        if(StringUtils.isNotEmpty(pageUtils.getKey())){
//            //关键字查询之后页码重新处理
//            sql = "select * from t_class_type where name like '%"+pageUtils.getKey()+"%' limit ?,?";
//        }
//        //计算 分页开始的位置
//        int startNo = pageUtils.getStart();
//        try {
//            //手动设置数据库字段属性映射
//            return queryRunner.query(sql
//                    , new BeanListHandler<ClassType>(ClassType.class),startNo,pageUtils.getPageSize());
//        } catch (SQLException throwables) {
//            throwables.printStackTrace();
//        }
//        return null;
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_class_type limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select * from t_class_type where name like '%"+pageUtils.getKey()+"%' limit ?,?";
        }
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {
            //手动设置数据库字段属性映射
            List<ClassType> list = queryRunner.query(sql, new ResultSetHandler<List<ClassType>>() {
                //存储返回结果的容器
                @Override
                public List<ClassType> handle(ResultSet resultSet) throws SQLException {
                    List<ClassType> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        ClassType entity = new ClassType();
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

    @Override
    public List<ClassType> list() {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_class_type ";
        try {
            //手动设置数据库字段属性映射
            List<ClassType> list = queryRunner.query(sql, new ResultSetHandler<List<ClassType>>() {
                //存储返回结果的容器
                @Override
                public List<ClassType> handle(ResultSet resultSet) throws SQLException {
                    List<ClassType> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        ClassType entity = new ClassType();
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

    @Override
    public int save(ClassType entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into t_class_type(name,notes) values(?,?)";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public ClassType findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_class_type where id = ?";
        try {
            return queryRunner.query(sql, new ResultSetHandler<ClassType>() {
                @Override
                public ClassType handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    if (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        ClassType entity = new ClassType();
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

    @Override
    public int updateById(ClassType entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update t_class_type set name = ?,notes = ? where id = ?";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from t_class_type where id = ?";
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
        String sql = "select count(1) from t_class_type ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select count(1) from t_class_type where name like '%"+pageUtils.getKey()+"%' or notes like '%"+pageUtils.getKey()+"%'";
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
