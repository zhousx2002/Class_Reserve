package com.wuwu.basic.service.impl;

import com.wuwu.basic.bean.ApplicationRecord;
import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.basic.bean.EchartsData3;
import com.wuwu.basic.dao.IApplicationRecordDao;
import com.wuwu.basic.dao.impl.ApplicationRecordDaoImpl;
import com.wuwu.basic.service.IApplicationRecordService;
import com.wuwu.basic.service.IClassRoomService;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class ApplicationRecordServiceImpl implements IApplicationRecordService {

    private IApplicationRecordDao dao = new ApplicationRecordDaoImpl();
    private IClassRoomService classRoomService = new ClassRoomServiceImpl();
    @Override
    public void listPage(PageUtils pageUtils, SysUser user) {
        List<ApplicationRecord> list = dao.listPage(pageUtils, user);
        //需要根据classId查询出对应的图片的img
        for(ApplicationRecord applicationRecord : list) {
            if (applicationRecord.getClassid() != null) {
                ClassRoom classRoom = classRoomService.findById(applicationRecord.getClassid());
                applicationRecord.setImg(classRoom.getImg());
            }
        }
        int count = dao.count(pageUtils, user);
        pageUtils.setList(list);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int count(PageUtils pageUtils, SysUser user) {
        return dao.count(pageUtils,user);
    }

    @Override
    public List<ApplicationRecord> list() {
        return dao.list();
    }

    @Override
    public List<EchartsData3> getEchartsData3() {

        return dao.getEchartsData3();
    }

    @Override
    public int save(ApplicationRecord entity) {
        return dao.save(entity);
    }

    @Override
    public ApplicationRecord findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(ApplicationRecord entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }
}
