package com.wuwu.basic.dao;

import com.wuwu.basic.bean.ApplicationRecord;
import com.wuwu.basic.bean.EchartsData3;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IApplicationRecordDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    List<ApplicationRecord> listPage(PageUtils pageUtils, SysUser user);
    List<ApplicationRecord> list();
    int save(ApplicationRecord entity);
    ApplicationRecord findById(int id);
    int updateById(ApplicationRecord entity);

    int deleteById(int id);

    int count(PageUtils pageUtils,SysUser user);

    List<EchartsData3> getEchartsData3();
}
