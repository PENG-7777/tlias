package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.*;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    /**
     * 分页查询
     */
    @Override
    public PageResult page(StudentQueryParam studentQueryParam) {
        //1. 设置分页参数
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());

        //2. 执行查询
        List<Student> empList = studentMapper.list(studentQueryParam);
        Page<Student> p = (Page<Student>) empList;

        //3. 封装结果
        return new PageResult(p.getTotal(), p.getResult());
    }

    /**
     * 新增
     */
    @Override
    public void add(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());

        studentMapper.insert(student);

    }

    /**
     * 根据主键ID查询学员
     */
    @Override
    public Student getById(Integer id){
        return studentMapper.getById(id);
    }

    /**
     * 修改学员信息
     */
    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateById(student);
    }

    /**
     * 批量删除学员信息
     */
    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    /**
     * 修改学员的违纪数据信息
     */
    public void updateViolation(Integer id,Integer score) {
        studentMapper.updateViolation(id,score);
    }


}
