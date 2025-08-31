package com.itheima.controller;

import com.itheima.anno.LogOperation;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    /**
     * 分页查询
     */
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam) {
        log.info("分页查询学生信息,:{}", studentQueryParam);
        PageResult pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 添加学生信息
     */
    @PostMapping
    @LogOperation
    public Result save(@RequestBody Student student){
        log.info("添加学生信息:{}", student);
        studentService.add(student);
        return Result.success();
    }

    /**
     * 根据主键ID查询学员
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("根据id查询学员信息:{}", id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }

    /**
     * 修改学生信息
     */
    @PutMapping
    @LogOperation
    public Result update(@RequestBody Student student) {
        log.info("修改学生信息:{}", student);
        studentService.update(student);
        return Result.success();
    }

    /**
     * 批量删除学生信息
     */
    @DeleteMapping("/{ids}")
    @LogOperation
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("批量删除学生信息:{}", ids);
        studentService.deleteByIds(ids);
        return Result.success();
    }

    /**
     * 修改学员的违纪数据信息
     */
    @PutMapping("violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Integer score) {
        log.info("修改学员的违纪数据信息:id={},score={}", id,score);
        studentService.updateViolation(id, score);
        return Result.success();
    }
}
