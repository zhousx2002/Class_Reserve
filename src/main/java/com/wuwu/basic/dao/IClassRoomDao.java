package com.wuwu.basic.dao;

import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IClassRoomDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    List<ClassRoom> listPage(PageUtils pageUtils);
    List<ClassRoom> list(ClassRoom classRoom);
    int save(ClassRoom entity);
    ClassRoom findById(int id);
    int updateById(ClassRoom entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);
}
