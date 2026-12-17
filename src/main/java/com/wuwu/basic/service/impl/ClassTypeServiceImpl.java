package com.wuwu.basic.service.impl;

import com.wuwu.basic.bean.ClassType;
import com.wuwu.basic.bean.Depart;
import com.wuwu.basic.dao.IClassTypeDao;
import com.wuwu.basic.dao.impl.ClassTypeImpl;
import com.wuwu.basic.service.IClassTypeService;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class ClassTypeServiceImpl implements IClassTypeService {
    private IClassTypeDao dao = new ClassTypeImpl();
    @Override
    public void listPage(PageUtils pageUtils) {
        //查询分页的数据
        List<ClassType> classTypes = dao.listPage(pageUtils);
        //查询满足查询条件的记录数
        int count = dao.count(pageUtils);
        //封装分页的数据
        pageUtils.setList(classTypes);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int save(ClassType entity) {
        return dao.save(entity);
    }

    @Override
    public ClassType findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(ClassType entity) {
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
    public List<ClassType> list() {
        return dao.list();
    }
}
