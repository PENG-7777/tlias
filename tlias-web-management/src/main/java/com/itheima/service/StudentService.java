package com.itheima.service;

import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    /**
     * 分页查询
     */
    PageResult page(StudentQueryParam studentQueryParam);

    /**
     * 添加学生
     */
    void add(Student student);

    /**
     * 根据主键ID查询学员
     */
    Student getById(Integer id);

    /**
     * 修改学员信息
     */
    void update(Student student);

    /**
     * 批量删除学员
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 修改学员的违纪数据信息
     */
    void updateViolation(Integer id,Integer score);
}
