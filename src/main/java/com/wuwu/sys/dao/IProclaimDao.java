package com.wuwu.sys.dao;

import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

/**
 * Dao层的接口对象
 */
public interface IProclaimDao {

    public List<SysProclaim> list(SysProclaim entity);

    public List<SysProclaim> listPage(PageUtils pageUtils);
    public int save(SysProclaim entity);
    public SysProclaim findById(int id);
    public int updateById(SysProclaim entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);


}
