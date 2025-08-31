package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;


public interface ClazzService {

    /**
     * 添加班级
     * */
    void add(Clazz clazz);

    /**
     * 分页查询-所有班级
     * */
    PageResult page(ClazzQueryParam clazzQueryParam);



    /**
     * 根据id删除班级
     * */
    Integer deleteById(Integer id);

    /**
     * 更新班级信息--查询回显
     * */
    Clazz getInfo(Integer id);

    /**
     * 更新班级信息
     * */
    void update(Clazz clazz);

    /**
     * 查询所有班级（用于添加学员信息时展示）
     * */
    List<Clazz> getAll();

}
