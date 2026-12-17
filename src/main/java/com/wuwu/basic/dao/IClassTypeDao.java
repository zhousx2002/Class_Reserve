package com.wuwu.basic.dao;

import com.wuwu.basic.bean.ClassType;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IClassTypeDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    List<ClassType> listPage(PageUtils pageUtils);
    List<ClassType> list();
    int save(ClassType entity);
    ClassType findById(int id);
    int updateById(ClassType entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);
}
