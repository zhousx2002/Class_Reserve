package com.wuwu.basic.dao;

import com.wuwu.basic.bean.Student;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IStudentDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    public List<Student> listPage(PageUtils pageUtils);
    public int save(Student entity);
    public Student findById(int id);
    public int updateById(Student entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    List<Student> list();
}
