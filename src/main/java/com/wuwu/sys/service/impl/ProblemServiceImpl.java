package com.wuwu.sys.service.impl;

import com.wuwu.sys.bean.SysProblem;
import com.wuwu.sys.dao.IProblemDao;
import com.wuwu.sys.dao.IProclaimDao;
import com.wuwu.sys.dao.impl.ProblemDaoImpl;
import com.wuwu.sys.dao.impl.ProclaimDaoImpl;
import com.wuwu.sys.service.IProblemService;
import com.wuwu.sys.service.IProclaimService;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class ProblemServiceImpl implements IProblemService {
    private IProblemDao dao =  new ProblemDaoImpl();

    @Override
    public List<SysProblem> list(SysProblem entity) {
        return dao.list(entity);
    }

    @Override
    public int save(SysProblem entity) {
        return dao.save(entity);
    }

    @Override
    public SysProblem findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(SysProblem entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }

    @Override
    public void listPage(PageUtils pageUtils) {
        //查询分页的数据
        List<SysProblem> list = dao.listPage(pageUtils);
        //查询满足查询条件的记录数
        int count = dao.count(pageUtils);
        //封装分页的数据
        pageUtils.setList(list);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int count(PageUtils pageUtils) {
        return dao.count(pageUtils);
    }

}
