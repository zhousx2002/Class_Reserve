package com.wuwu.sys.service;

import com.wuwu.sys.bean.SysRole;
import com.wuwu.sys.bean.SysRoleMenu;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IRoleService {
    public List<SysRole> list(SysRole entity);

    public int save(SysRole entity);
    public SysRole findById(int id);
    public int updateById(SysRole entity);

    int deleteById(int id);

    void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    boolean checkRoleDispatch(int id);

    void deleteMenuByRoleId(int id);

    void saveDispatcherMenu(int roleId, String menuId);

    List<SysRoleMenu> queryByRoleId(int roleId);
}
