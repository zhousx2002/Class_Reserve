package com.wuwu.basic.service;

import com.wuwu.basic.bean.Classes;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IClassesService {
     void listPage(PageUtils pageUtils);
     int save(Classes entity);
    Classes findById(int id);
     int updateById(Classes entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    List<Classes> list(Classes cls);
}
