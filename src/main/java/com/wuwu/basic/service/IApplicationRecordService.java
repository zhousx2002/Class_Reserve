package com.wuwu.basic.service;

import com.wuwu.basic.bean.ApplicationRecord;
import com.wuwu.basic.bean.EchartsData3;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IApplicationRecordService {
    void listPage(PageUtils pageUtils, SysUser user);
    int save(ApplicationRecord entity);
    ApplicationRecord findById(int id);
    int updateById(ApplicationRecord entity);

    int deleteById(int id);

    int count(PageUtils pageUtils,SysUser user);

    List<ApplicationRecord> list();

    List<EchartsData3> getEchartsData3();
}
