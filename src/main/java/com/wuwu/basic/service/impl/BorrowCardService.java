package com.wuwu.basic.service.impl;

import com.wuwu.basic.bean.BorrowCard;
import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.basic.dao.IBorrowCardDao;
import com.wuwu.basic.dao.impl.BorrowCardDaoImpl;
import com.wuwu.basic.service.IBorrowCardService;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class BorrowCardService implements IBorrowCardService {
    private IBorrowCardDao dao = new BorrowCardDaoImpl();
    @Override
    public void listPage(PageUtils pageUtils, SysUser user) {
        //查询分页的数据
        List<BorrowCard> borrowCards = dao.listPage(pageUtils,user);
        //查询满足查询条件的记录数
        int count = dao.count(pageUtils,user);
        //封装分页的数据
        pageUtils.setList(borrowCards);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int count(PageUtils pageUtils,SysUser user) {
        return dao.count(pageUtils,user);
    }

    @Override
    public List<BorrowCard> list() {
        return dao.list();
    }

    @Override
    public List<BorrowCard> listCanUseCard(Integer userId) {

        return dao.listCanUseCard(userId);
    }

    @Override
    public int save(BorrowCard entity) {
        return dao.save(entity);
    }

    @Override
    public int updateById(BorrowCard entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }

    @Override
    public BorrowCard findById(int id) {
        return dao.findById(id);
    }

}
