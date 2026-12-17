package com.wuwu.basic.service;

import com.wuwu.basic.bean.ClassType;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IClassTypeService {
    void listPage(PageUtils pageUtils);
    int save(ClassType entity);
    ClassType findById(int id);
    int updateById(ClassType entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    List<ClassType> list();
}
