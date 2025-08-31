package com.itheima.service;

import com.itheima.pojo.ClazzOption;
import com.itheima.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {


    /**
     * 统计各个职位的员工人数
     */
    JobOption getEmpJobData();


    /**
     * 统计员工性别信息
     */
    List<Map> getEmpGenderData();

    /**
     * 统计各个班级的学生人数
     */
    ClazzOption getClazzStudentData();

    /**
     * 统计学员的学历信息
     */
    List<Map> getStudentDegreeData();
}
