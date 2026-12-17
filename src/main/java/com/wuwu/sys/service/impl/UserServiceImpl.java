package com.wuwu.sys.service.impl;

import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.dao.IUserDao;
import com.wuwu.sys.dao.impl.UserDaoImpl;
import com.wuwu.sys.service.IUserService;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

/**
 * service的接口实现
 * 1.完成具体的业务处理
 * 2.调用Dao处理数据库的业务
 */
public class UserServiceImpl implements IUserService {

    private IUserDao dao = new UserDaoImpl();

    @Override
    public List<SysUser> list(SysUser user) {
        return dao.list(user);  //查询数据库中所有的用户信息，把信息返回给调用者Servlet
    }

    @Override
    public int save(SysUser user) {
        return dao.save(user);
    }


    public int register(SysUser user) {
        return dao.register(user);
    }

    /**
     * 根据id进行填充数据
     * @param id
     * @return
     */
    @Override
    public SysUser findById(int id) {
        return dao.findById(id);
    }

    /**
     * 更新操作
     * @param user
     * @return
     */
    @Override
    public int updateById(SysUser user) {
        return dao.updateById(user);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }

    @Override
    public void listPage(PageUtils pageUtils) {
        List<SysUser> list = dao.listPage(pageUtils);
        int count = dao.count(pageUtils);
        //封装分页的数据
        pageUtils.setList(list);
        pageUtils.setTotalCount(count);

    }

    @Override
    public int count(PageUtils pageUtils) {
        return dao.count(pageUtils);
    }

    @Override
    public SysUser findByName(String userName) {
        List<SysUser> list = dao.findByName(userName);
        return list != null && list.size() > 0 ? list.get(0):null;
    }

    @Override
    public void updPassword(SysUser user) {
        dao.updPassword(user);
    }

}
