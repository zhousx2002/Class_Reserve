package com.wuwu.basic.dao.impl;

import com.wuwu.basic.bean.Classes;
import com.wuwu.basic.bean.Student;
import com.wuwu.basic.dao.IStudentDao;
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

public class StudentDaoImpl implements IStudentDao {
    @Override
    public List<Student> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_student limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select * from t_student where name like '%"+pageUtils.getKey()+"%' limit ?,?";
        }
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {
            //手动设置数据库字段属性映射
            List<Student> list = queryRunner.query(sql
                    , new BeanListHandler<Student>(Student.class),startNo,pageUtils.getPageSize());
            return list;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    /**
     * 新增学生
     * @param entity
     * @return
     */
    @Override
    public int save(Student entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into t_student(account,name,stuno,age,gender,email,img,talephone,classid,classname,departname) values(?,?,?,?,?,?,?,?,?,?,?)";
        try {
            return queryRunner.update(sql, entity.getAccount(), entity.getName(), entity.getStuno(), entity.getAge(),
                    entity.getGender(), entity.getEmail(),entity.getImg(), entity.getTalephone(),
                    entity.getClassid(), entity.getClassname(), entity.getDepartname());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public Student findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_student where id = ?";
        try {
            //手动设置数据库字段属性映射
            List<Student> list = queryRunner.query(sql
                    , new BeanListHandler<Student>(Student.class),id);
            if(list != null && list.size() > 0){
                return list.get(0);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    /**
     * 更新学生信息
     * @param entity
     * @return
     */
    @Override
    public int updateById(Student entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update t_student set account = ?, name = ?, stuno = ?, age = ?, gender = ?, email = ?, img = ?, talephone = ?, classid = ?, classname = ?, departname = ? where id = ?";
        try {
            return queryRunner.update(sql, entity.getAccount(), entity.getName(), entity.getStuno(), entity.getAge(),
                    entity.getGender(), entity.getEmail(),entity.getImg(), entity.getTalephone(),
                    entity.getClassid(), entity.getClassname(), entity.getDepartname(), entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    /**
     * 删除学生信息
     * @param id
     * @return
     */
    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from t_student where id = ?";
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
        String sql = "select count(1) from t_student ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql = "select count(1) from t_student where name like '%"+pageUtils.getKey()+"%' ";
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
     * 查询所有数据
     * @return
     */
    @Override
    public List<Student> list() {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_student ";
        try {
            //手动设置数据库字段属性映射
            List<Student> list = queryRunner.query(sql
                    , new BeanListHandler<Student>(Student.class));
            return list;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }
}
