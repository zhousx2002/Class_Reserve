package com.wuwu.basic.service.impl;

import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.basic.dao.IClassRoomDao;
import com.wuwu.basic.dao.impl.ClassRoomImpl;
import com.wuwu.basic.service.IClassRoomService;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class ClassRoomServiceImpl implements IClassRoomService {
    private IClassRoomDao dao = new ClassRoomImpl();
    @Override
    public void listPage(PageUtils pageUtils) {
        //查询分页的数据
        List<ClassRoom> ClassRooms = dao.listPage(pageUtils);
        for (ClassRoom classRoom : ClassRooms){
            String notes = classRoom.getNotes();
            if(notes.length() > 8){
                classRoom.setNotes(notes.substring(0,7) + "...");
            }
        }
        //查询满足查询条件的记录数
        int count = dao.count(pageUtils);
        //封装分页的数据
        pageUtils.setList(ClassRooms);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int save(ClassRoom entity) {
        return dao.save(entity);
    }

    @Override
    public ClassRoom findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(ClassRoom entity) {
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
    public List<ClassRoom> list(ClassRoom classRoom) {
        return dao.list(classRoom);
    }
}
