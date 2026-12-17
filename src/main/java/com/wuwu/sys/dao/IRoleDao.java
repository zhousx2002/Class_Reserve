package com.wuwu.sys.dao;

import com.wuwu.sys.bean.SysRole;
import com.wuwu.sys.bean.SysRoleMenu;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

/**
 * Dao层的接口对象
 */
public interface IRoleDao {
    /**
     * 查询所有用户信息
     * @return
     */
    public List<SysRole> list(SysRole entity);

    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    public List<SysRole> listPage(PageUtils pageUtils);
    public int save(SysRole entity);
    public SysRole findById(int id);
    public int updateById(SysRole entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    void deleteMenuByRoleId(int id);

    void saveDispatcherMenu(int roleId, String menuId);

    List<SysRoleMenu> queryByRoleId(int roleId);
}
