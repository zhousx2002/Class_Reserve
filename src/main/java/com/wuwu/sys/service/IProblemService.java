package com.wuwu.sys.service;

import com.wuwu.sys.bean.SysProblem;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IProblemService {

    public List<SysProblem> list(SysProblem entity);

    public int save(SysProblem entity);
    public SysProblem findById(int id);
    public int updateById(SysProblem entity);

    int deleteById(int id);

    void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

}
