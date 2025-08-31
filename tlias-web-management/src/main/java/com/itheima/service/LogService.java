package com.itheima.service;


import com.itheima.pojo.PageResult;

public interface LogService {
    /**
     * 分页查询操作日志
     */
    PageResult page(Integer page, Integer pageSize);
}
