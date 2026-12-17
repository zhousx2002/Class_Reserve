package com.wuwu.sys.service;

import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IUserService {

    public List<SysUser> list(SysUser entity);

    public int save(SysUser entity);

    public int register(SysUser entity);
    public SysUser findById(int id);
    public int updateById(SysUser entity);

    int deleteById(int id);

    void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    SysUser findByName(String userName);

    public void updPassword(SysUser entity);
}
