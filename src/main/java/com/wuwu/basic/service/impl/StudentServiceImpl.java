package com.wuwu.basic.service.impl;

import com.wuwu.basic.bean.Student;
import com.wuwu.basic.dao.IStudentDao;
import com.wuwu.basic.dao.impl.StudentDaoImpl;
import com.wuwu.basic.service.IStudentService;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public class StudentServiceImpl implements IStudentService {
    private IStudentDao dao = new StudentDaoImpl();
    @Override
    public void listPage(PageUtils pageUtils) {
        List<Student> students = dao.listPage(pageUtils);
        int count = dao.count(pageUtils);
        pageUtils.setList(students);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int save(Student entity) {
        return dao.save(entity);
    }

    @Override
    public Student findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(Student entity) {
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
    public List<Student> list() {
        return dao.list();
    }
}
