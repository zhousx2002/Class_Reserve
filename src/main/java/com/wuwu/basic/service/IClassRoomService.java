package com.wuwu.basic.service;

import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IClassRoomService {
    void listPage(PageUtils pageUtils);
    int save(ClassRoom entity);
    ClassRoom findById(int id);
    int updateById(ClassRoom entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    List<ClassRoom> list(ClassRoom classRoom);
}
