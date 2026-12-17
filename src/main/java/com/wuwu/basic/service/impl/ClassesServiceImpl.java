package com.wuwu.basic.service.impl;

import com.wuwu.basic.bean.Classes;
import com.wuwu.basic.dao.IClassesDao;
import com.wuwu.basic.dao.impl.ClassesDaoImpl;
import com.wuwu.basic.service.IClassesService;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class ClassesServiceImpl implements IClassesService {
    private IClassesDao dao = new ClassesDaoImpl();

    @Override
    public void listPage(PageUtils pageUtils) {
        //查询分页的数据
        List<Classes> list = dao.listPage(pageUtils);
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

    @Override
    public List<Classes> list(Classes cls) {

        return dao.list(cls);
    }

    @Override
    public int save(Classes entity) {
        return dao.save(entity);
    }

    @Override
    public Classes findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(Classes entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }
}
