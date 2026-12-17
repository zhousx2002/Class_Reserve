package com.wuwu.basic.service.impl;

import com.wuwu.basic.bean.Depart;
import com.wuwu.basic.dao.IDepartDao;
import com.wuwu.basic.dao.impl.DepartDaoImpl;
import com.wuwu.basic.service.IDepartService;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class DepartServiceImpl implements IDepartService {
    private IDepartDao dao = new DepartDaoImpl();

    @Override
    public void listPage(PageUtils pageUtils) {
        //查询分页的数据
        List<Depart> list = dao.listPage(pageUtils);
        //查询满足查询条件的记录数
        int count = dao.count(pageUtils);
        //封装分页的数据
        pageUtils.setList(list);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int save(Depart entity) {
        return dao.save(entity);
    }

    @Override
    public Depart findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(Depart entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }

    @Override
    public int count(PageUtils pageUtils) {
        return dao.count(pageUtils);
    }

    @Override
    public List<Depart> list() {
        return dao.list();
    }

}
