package com.wuwu.sys.dao;

import com.wuwu.sys.bean.SysProblem;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

/**
 * Dao层的接口对象
 */
public interface IProblemDao {

    public List<SysProblem> list(SysProblem entity);

    public List<SysProblem> listPage(PageUtils pageUtils);
    public int save(SysProblem entity);
    public SysProblem findById(int id);
    public int updateById(SysProblem entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);


}
