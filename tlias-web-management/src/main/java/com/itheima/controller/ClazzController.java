package com.itheima.controller;

import com.itheima.anno.LogOperation;
import com.itheima.pojo.*;
import com.itheima.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    /**
     * 添加班级
     */
    @PostMapping
    @LogOperation
    public Result save(@RequestBody Clazz clazz) {
        clazzService.add(clazz);
        log.info("添加班级, clazz={}", clazz);
        return Result.success();
    }


    /**
     * 按条件查询班级信息
     * */
    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam) {
        log.info("查询班级信息,{}", clazzQueryParam);
        PageResult pageResult= clazzService.page(clazzQueryParam);
        return Result.success(pageResult);
    }


    /**
     * 根据id删除班级信息
     * */
    @DeleteMapping("/{id}")
    @LogOperation
    public Result delete(@PathVariable Integer id) {
        log.info("根据id删除班级信息, id={}", id);
        Integer count = clazzService.deleteById(id);
        if(count == 0){
            return Result.success();
        }else{
            return Result.error("对不起，当前班级下有学员，不能直接删除");
        }


    }

    /**
     * 更新班级信息--查询回显
     * */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("查询回显: id={}", id);
        Clazz clazz = clazzService.getInfo(id);
        return Result.success(clazz);
    }

    /**
     * 更新班级信息
     * */
    @PutMapping
    @LogOperation
    public Result update(@RequestBody Clazz clazz) {
        log.info("修改班级信息：{}",clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    /**
     * 查询所有班级（用于添加学员信息时展示）
     * */
    @GetMapping("/list")
    public Result list() {
        log.info("查询所有班级（用于添加学员信息时展示）");
        List<Clazz> clazzList = clazzService.getAll();
        return Result.success(clazzList);
    }




}
