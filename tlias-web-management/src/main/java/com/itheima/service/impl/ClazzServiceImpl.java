package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.Emp;
import com.itheima.pojo.PageResult;
import com.itheima.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;

    /**
     * 添加班级
     */
    @Override
    public void add(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazz.setStatus(calculateStatus(clazz));
        clazzMapper.add(clazz);
    }


    /**
     * 按条件查询所有班级
     */
    @Override
    public PageResult page(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(),clazzQueryParam.getPageSize());
        List<Clazz> clazzList = clazzMapper.list(clazzQueryParam);
        Page<Clazz> p = (Page<Clazz>)clazzList;

        return new PageResult(p.getTotal(),p.getResult());
    }


    /**
     * 根据id删除班级
     * */
    @Override
    public Integer deleteById(Integer id){
        Integer count = clazzMapper.countStudentByClazzId(id);
        clazzMapper.deleteById(id);
        return count;
    }

    /**
     * 更新班级信息--查询回显
     * */
    @Override
    public Clazz getInfo(Integer id){
        return clazzMapper.getInfo(id);
    }

    /**
     * 更新班级信息
     * */
    @Override
    @Transactional
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazz.setStatus(calculateStatus(clazz));
        clazzMapper.update(clazz);
    }

    /**
     * 查询所有班级（用于添加学员信息时展示）
     * */
    public List<Clazz> getAll(){
        List<Clazz> clazzList = clazzMapper.getAll();
        return clazzList;
    }

    /**
     * 根据当前时间和开课/结课时间计算班级状态
     */
    public String calculateStatus(Clazz clazz) {
        LocalDate now = LocalDate.now();
        // 检查时间有效性
        if (clazz.getBeginDate() == null || clazz.getEndDate() == null) {
            return  "未设置时间";
        }
        // 根据时间规则设置状态
        if (now.isAfter(clazz.getEndDate())) {
            return  "已结课";
        } else if (now.isBefore(clazz.getBeginDate())) {
            return "未开班";
        } else {
            return "在读中";
        }
    }
}
