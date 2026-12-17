package com.wuwu.sys.service.impl;

import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.dao.IMenuDao;
import com.wuwu.sys.dao.IProclaimDao;
import com.wuwu.sys.dao.IUserDao;
import com.wuwu.sys.dao.impl.MenuDaoImpl;
import com.wuwu.sys.dao.impl.ProclaimDaoImpl;
import com.wuwu.sys.dao.impl.UserDaoImpl;
import com.wuwu.sys.service.IProclaimService;
import com.wuwu.sys.service.IUserService;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class ProclaimServiceImpl implements IProclaimService {
    private IProclaimDao dao =  new ProclaimDaoImpl();

    @Override
    public List<SysProclaim> list(SysProclaim entity) {
        return dao.list(entity);
    }

    @Override
    public int save(SysProclaim entity) {
        return dao.save(entity);
    }

    @Override
    public SysProclaim findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(SysProclaim entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }

    @Override
    public void listPage(PageUtils pageUtils) {
        //查询分页的数据
        List<SysProclaim> list = dao.listPage(pageUtils);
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
