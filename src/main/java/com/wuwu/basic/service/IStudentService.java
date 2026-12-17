package com.wuwu.basic.service;

import com.wuwu.basic.bean.Student;
import com.wuwu.sys.utils.PageUtils;

import java.util.List;

public interface IStudentService {
    public void listPage(PageUtils pageUtils);
    public int save(Student entity);
    public Student findById(int id);
    public int updateById(Student entity);

    int deleteById(int id);

    int count(PageUtils pageUtils);

    List<Student> list();
}
