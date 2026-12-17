package com.wuwu.basic.service;

import com.wuwu.basic.bean.BorrowCard;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IBorrowCardService {
    void listPage(PageUtils pageUtils, SysUser user);
    int save(BorrowCard entity);
    BorrowCard findById(int id);
    int updateById(BorrowCard entity);

    int deleteById(int id);

    int count(PageUtils pageUtils,SysUser user);

    List<BorrowCard> list();

    List<BorrowCard> listCanUseCard(Integer id);
}
