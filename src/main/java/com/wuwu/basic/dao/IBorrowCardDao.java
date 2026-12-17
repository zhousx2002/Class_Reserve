package com.wuwu.basic.dao;

import com.wuwu.basic.bean.BorrowCard;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IBorrowCardDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    List<BorrowCard> listPage(PageUtils pageUtils, SysUser user);
    List<BorrowCard> list();
    int save(BorrowCard entity);
    BorrowCard findById(int id);
    int updateById(BorrowCard entity);

    int deleteById(int id);

    int count(PageUtils pageUtils,SysUser user);

    List<BorrowCard> listCanUseCard(Integer userId);
}
