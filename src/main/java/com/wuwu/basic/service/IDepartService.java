package com.wuwu.basic.service;

import com.wuwu.basic.bean.Depart;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IDepartService {
    public void listPage(PageUtils pageUtils);
    public int save(Depart entity);
    public Depart findById(int id);
    public int updateById(Depart entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    List<Depart> list();
}
