package com.wuwu.basic.dao.impl;

import com.wuwu.basic.bean.BorrowCard;
import com.wuwu.basic.dao.IBorrowCardDao;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.MyDbUtils;
import com.wuwu.sys.utils.PageUtils;
import com.wuwu.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BorrowCardDaoImpl implements IBorrowCardDao {
    /**
     * 条件查询
     * @param pageUtils 分页数据
     * @return
     */
    @Override
    public List<BorrowCard> listPage(PageUtils pageUtils, SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_apply_card where 1 = 1";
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
            List<BorrowCard> list = queryRunner.query(sql, new ResultSetHandler<List<BorrowCard>>() {
                //存储返回结果的容器
                @Override
                public List<BorrowCard> handle(ResultSet resultSet) throws SQLException {
                    List<BorrowCard> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        BorrowCard entity = new BorrowCard();
                        entity.setId(resultSet.getInt("id"));
                        entity.setStuid(resultSet.getInt("stuid"));
                        entity.setUserid(resultSet.getInt("userid"));
                        entity.setStuname(resultSet.getString("stuname"));
                        entity.setState(resultSet.getInt("state"));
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

    /**
     * 查询所有
     * @return
     */
    @Override
    public List<BorrowCard> list() {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_apply_card ";
        try {
            //手动设置数据库字段属性映射
            List<BorrowCard> list = queryRunner.query(sql, new ResultSetHandler<List<BorrowCard>>() {
                //存储返回结果的容器
                @Override
                public List<BorrowCard> handle(ResultSet resultSet) throws SQLException {
                    List<BorrowCard> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        BorrowCard entity = new BorrowCard();
                        entity.setId(resultSet.getInt("id"));
                        entity.setUserid(resultSet.getInt("userid"));
                        entity.setStuid(resultSet.getInt("stuid"));
                        entity.setStuname(resultSet.getString("stuname"));
                        entity.setState(resultSet.getInt("state"));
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
    public BorrowCard findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_apply_card where id = ?";
        try {
            return queryRunner.query(sql, new ResultSetHandler<BorrowCard>() {
                @Override
                public BorrowCard handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    if (resultSet.next()) {
                        //每次循环一次entity存储一条数据
                        BorrowCard entity = new BorrowCard();
                        entity.setId(resultSet.getInt("id"));
                        entity.setStuid(resultSet.getInt("stuid"));
                        entity.setUserid(resultSet.getInt("userid"));
                        entity.setStuname(resultSet.getString("stuname"));
                        entity.setState(resultSet.getInt("state"));
                        entity.setStarttime(resultSet.getDate("starttime"));
                        entity.setEndtime(resultSet.getDate("endtime"));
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
    public int save(BorrowCard entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "insert into t_apply_card(stuid,userid,stuname,state,starttime,endtime) values(?,?,?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getStuid(),entity.getUserid(),entity.getStuname(),entity.getState(),entity.getStarttime(),entity.getEndtime());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int updateById(BorrowCard entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "update t_apply_card set stuid = ?, userid = ?, stuname = ?, state = ?, starttime = ?, endtime = ? where id = ?";
        try {
            return queryRunner.update(sql,entity.getStuid(),entity.getUserid(),entity.getStuname(),entity.getState(),entity.getStarttime(),entity.getEndtime(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "delete from t_apply_card where id = ?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int count(PageUtils pageUtils,SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select count(1) from t_apply_card where 1 = 1 ";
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
    public List<BorrowCard> listCanUseCard(Integer userId) {
        QueryRunner queryRunner = MyDbUtils.getQueryRunner();
        String sql = "select * from t_apply_card where userid = ? and state = 0 ";
        try {
            //手动设置数据库字段属性映射
            List<BorrowCard> list = queryRunner.query(sql, new ResultSetHandler<List<BorrowCard>>() {
                //存储返回结果的容器
                @Override
                public List<BorrowCard> handle(ResultSet resultSet) throws SQLException {
                    List<BorrowCard> list = new ArrayList<>();
                    while (resultSet.next()) {
                        //每次循环一次user存储一条数据
                        BorrowCard entity = new BorrowCard();
                        entity.setId(resultSet.getInt("id"));
                        entity.setUserid(resultSet.getInt("userid"));
                        entity.setStuid(resultSet.getInt("stuid"));
                        entity.setStuname(resultSet.getString("stuname"));
                        entity.setState(resultSet.getInt("state"));
                        entity.setStarttime(resultSet.getDate("starttime"));
                        entity.setEndtime(resultSet.getDate("endtime"));
                        list.add(entity); //把查询的记录封装到集合容器中
                    }
                    return list; //返回查询的结果
                }
            },userId);
            return list;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }
}
