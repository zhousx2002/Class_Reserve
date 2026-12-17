package com.wuwu.basic.dao.impl;

import com.wuwu.basic.bean.ApplicationRecord;
import com.wuwu.basic.bean.BorrowCard;
import com.wuwu.basic.bean.EchartsData3;
import com.wuwu.basic.dao.IApplicationRecordDao;
import com.wuwu.sys.bean.SysUser;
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

public class ApplicationRecordDaoImpl implements IApplicationRecordDao {

    @Override
    public List<ApplicationRecord> listPage(PageUtils pageUtils, SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_apply_record where 1 = 1";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql += " and stuname like '%"+pageUtils.getKey()+"%' ";
        }
        if(user != null && user.getIsAdmin() == false){
            //不是管理员
            sql += " and userid = " + user.getId();
        }
        sql += " limit ?,? ";
        //计算 分页开始的位置
        int startNo = pageUtils.getStart();
        try {
            //手动设置数据库字段属性映射
            List<ApplicationRecord> list = queryRunner.query(sql, new ResultSetHandler<List<ApplicationRecord>>() {
                //存储返回结果的容器
                @Override
                public List<ApplicationRecord> handle(ResultSet resultSet) throws SQLException {
                    List<ApplicationRecord> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        ApplicationRecord entity = new ApplicationRecord();
                        entity.setId(resultSet.getInt("id"));
                        entity.setCardid(resultSet.getInt("cardid"));
                        entity.setClassid(resultSet.getInt("classid"));
                        entity.setClassname(resultSet.getString("classname"));
                        entity.setUserid(resultSet.getInt("userid"));
                        entity.setStuname(resultSet.getString("stuname"));
                        entity.setStarttime(resultSet.getDate("starttime"));
                        entity.setEndtime(resultSet.getDate("endtime"));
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
    public int count(PageUtils pageUtils, SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select count(1) from t_apply_record where 1 = 1 ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //关键字查询之后页码重新处理
            sql += " and stuname like '%"+pageUtils.getKey()+"%' ";
        }
        if(user != null && user.getIsAdmin() == false){
            //不是管理员
            sql += " and userid = " + user.getId();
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
    public List<ApplicationRecord> list() {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_apply_record ";
        try {
            //手动设置数据库字段属性映射
            List<ApplicationRecord> list = queryRunner.query(sql, new ResultSetHandler<List<ApplicationRecord>>() {
                //存储返回结果的容器
                @Override
                public List<ApplicationRecord> handle(ResultSet resultSet) throws SQLException {
                    List<ApplicationRecord> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        ApplicationRecord entity = new ApplicationRecord();
                        entity.setId(resultSet.getInt("id"));
                        entity.setCardid(resultSet.getInt("cardid"));
                        entity.setClassid(resultSet.getInt("classid"));
                        entity.setClassname(resultSet.getString("classname"));
                        entity.setUserid(resultSet.getInt("userid"));
                        entity.setStuname(resultSet.getString("stuname"));
                        entity.setStarttime(resultSet.getDate("starttime"));
                        entity.setEndtime(resultSet.getDate("endtime"));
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
    public int save(ApplicationRecord entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into t_apply_record(cardid,classid,classname,userid,stuname) values(?,?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getCardid(),entity.getClassid(),entity.getClassname(),entity.getUserid(),entity.getStuname());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public ApplicationRecord findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_apply_record where id = ?";
        try {
            //手动设置数据库字段属性映射
            return queryRunner.query(sql, new ResultSetHandler<ApplicationRecord>() {
                //存储返回结果的容器
                @Override
                public ApplicationRecord handle(ResultSet resultSet) throws SQLException {
                    if (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        ApplicationRecord entity = new ApplicationRecord();
                        entity.setId(resultSet.getInt("id"));
                        entity.setCardid(resultSet.getInt("cardid"));
                        entity.setClassid(resultSet.getInt("classid"));
                        entity.setClassname(resultSet.getString("classname"));
                        entity.setUserid(resultSet.getInt("userid"));
                        entity.setStuname(resultSet.getString("stuname"));
                        entity.setStarttime(resultSet.getDate("starttime"));
                        entity.setEndtime(resultSet.getDate("endtime"));
                        return entity;
                    }
                    return null; //返回查询的结果
                }
            },id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int updateById(ApplicationRecord entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update t_apply_record set endtime = now() where id = ?";
        try {
            return queryRunner.update(sql,entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from t_apply_record where id = ?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<EchartsData3> getEchartsData3() {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "SELECT t3.departname name,COUNT(1) recodernum FROM (SELECT id,userid,(SELECT t2.departname FROM t_student t2 WHERE t2.account = t1.userid ) departname FROM t_apply_record t1 ) t3 GROUP BY t3.departname ";
        try {
            return queryRunner.query(sql,
                    new BeanListHandler<EchartsData3>(EchartsData3.class));
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }
}
