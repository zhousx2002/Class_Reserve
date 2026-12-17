package com.wuwu.sys.dao;

import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

/**
 * Dao层的接口对象
 */
public interface IUserDao {
    /**
     * 查询所有用户信息
     * @return
     */
    public List<SysUser> list(SysUser entity);

    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    public List<SysUser> listPage(PageUtils pageUtils);
    public int save(SysUser entity);
    public int register(SysUser entity);
    public SysUser findById(int id);
    public int updateById(SysUser entity);
    public int updPassword(SysUser entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    List<SysUser> findByName(String userName);

}
