package com.itheima.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentQueryParam {
    private Integer page; // 查询的页码
    private Integer pageSize; // 每页记录数
    private Integer clazzId; // 班级id
    private String name; // 学生姓名
    private Integer degree; // 学历
}
