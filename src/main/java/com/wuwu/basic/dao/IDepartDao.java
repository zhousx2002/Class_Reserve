package com.wuwu.basic.dao;

import com.wuwu.basic.bean.Depart;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IDepartDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    public List<Depart> listPage(PageUtils pageUtils);
    public int save(Depart entity);
    public Depart findById(int id);
    public int updateById(Depart entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    List<Depart> list();
}
