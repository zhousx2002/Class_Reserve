package com.wuwu.sys.service;

import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IProclaimService {

    public List<SysProclaim> list(SysProclaim entity);

    public int save(SysProclaim entity);
    public SysProclaim findById(int id);
    public int updateById(SysProclaim entity);

    int deleteById(int id);

    void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

}
