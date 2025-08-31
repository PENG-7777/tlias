package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzQueryParam {

    private Integer page; // 查询的页码
    private Integer pageSize; // 每页记录数
    private String name; // 班级名称
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin; // 结课时间范围--开始时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end; // 结课时间范围--结束时间
}
