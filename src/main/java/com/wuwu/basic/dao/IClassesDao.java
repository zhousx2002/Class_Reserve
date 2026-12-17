package com.wuwu.basic.dao;

import com.wuwu.basic.bean.Classes;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IClassesDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
     List<Classes> listPage(PageUtils pageUtils);
    int count(PageUtils pageUtils);
     Classes findById(int id);

     int save(Classes entity);
     int updateById(Classes entity);

    int deleteById(int id);

    List<Classes> list(Classes cls);
}
