package com.itheima.controller;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/log")
public class OperateLogController {

    @Autowired
    private LogService LogService;

    @GetMapping("/page")
    public Result list(Integer page, Integer pageSize){
        log.info("查询所有操作日志");
        PageResult pageResult = LogService.page(page, pageSize);
        return Result.success(pageResult);
    }
}
