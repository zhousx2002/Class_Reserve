package com.wuwu.basic.dao.impl;

import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.basic.dao.IClassRoomDao;
import com.wuwu.sys.utils.MyDbUtils;
import com.wuwu.sys.utils.PageUtils;
import com.wuwu.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClassRoomImpl implements IClassRoomDao {
    @Override
    public List<ClassRoom> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_classrooms limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select * from t_classrooms where name like '%"+pageUtils.getKey()+"%'  or notes like '%"+pageUtils.getKey()+"%' or classtype like '%"+pageUtils.getKey()+"%' limit ?,?";
        }
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {
            //手动设置数据库字段属性映射
            List<ClassRoom> list = queryRunner.query(sql, new ResultSetHandler<List<ClassRoom>>() {
                //存储返回结果的容器
                @Override
                public List<ClassRoom> handle(ResultSet resultSet) throws SQLException {
                    List<ClassRoom> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        ClassRoom entity = new ClassRoom();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setCapacity(resultSet.getString("capacity"));
                        entity.setClasstype(resultSet.getString("classtype"));
                        entity.setImg(resultSet.getString("img"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setState(resultSet.getInt("state"));
                        entity.setTypeId(resultSet.getInt("type_id"));
                        entity.setTypename(resultSet.getString("typename"));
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
    public List<ClassRoom> list(ClassRoom classRoom) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_classrooms where 1 = 1";
        if(classRoom != null){
            if(classRoom.getTypeId() != null && classRoom.getTypeId() > 0 ){
                sql += " and type_id = " + classRoom.getTypeId();
            }
        }
        try {
            //手动设置数据库字段属性映射
            List<ClassRoom> list = queryRunner.query(sql, new ResultSetHandler<List<ClassRoom>>() {
                //存储返回结果的容器
                @Override
                public List<ClassRoom> handle(ResultSet resultSet) throws SQLException {
                    List<ClassRoom> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        ClassRoom entity = new ClassRoom();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setCapacity(resultSet.getString("capacity"));
                        entity.setClasstype(resultSet.getString("classtype"));
                        entity.setImg(resultSet.getString("img"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setState(resultSet.getInt("state"));
                        entity.setTypeId(resultSet.getInt("type_id"));
                        entity.setTypename(resultSet.getString("typename"));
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
    public int save(ClassRoom entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into t_classrooms(name,notes,capacity,classtype,img,state,type_id,typename) values(?,?,?,?,?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes(),entity.getCapacity(),
                    entity.getClasstype(),entity.getImg(),entity.getState(),
                    entity.getTypeId(),entity.getTypename());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public ClassRoom findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_classrooms where id = ?";
        try {
            return queryRunner.query(sql, new ResultSetHandler<ClassRoom>() {
                @Override
                public ClassRoom handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    if (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        ClassRoom entity = new ClassRoom();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setCapacity(resultSet.getString("capacity"));
                        entity.setClasstype(resultSet.getString("classtype"));
                        entity.setImg(resultSet.getString("img"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setState(resultSet.getInt("state"));
                        entity.setTypeId(resultSet.getInt("type_id"));
                        entity.setTypename(resultSet.getString("typename"));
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
    public int updateById(ClassRoom entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update t_classrooms set name = ?, notes = ?, capacity = ?, classtype = ?, img = ?, state = ?, type_id = ?, typename = ? where id = ?";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes(),entity.getCapacity(),
                    entity.getClasstype(),entity.getImg(),entity.getState(),
                    entity.getTypeId(),entity.getTypename(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from t_classrooms where id = ?";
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
        String sql = "select count(1) from t_classrooms ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select count(1) from t_classrooms where name like '%"+pageUtils.getKey()+"%' or notes like '%"+pageUtils.getKey()+"%' or classtype like '%"+pageUtils.getKey()+"%' ";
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
