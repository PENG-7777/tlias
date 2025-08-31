package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    /**
     * 按条件查询学生信息
     */
    List<Student> list(StudentQueryParam studentQueryParam);

    /**
     * 添加学生信息
     */
    @Insert("insert into student(name, no, gender, phone, id_card, is_college, address, degree, graduation_date, clazz_id, create_time, update_time) " +
            "values (#{name},#{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree},#{graduationDate},#{clazzId},#{createTime},#{updateTime})")
    void insert(Student student);

    /**
     * 根据主键ID查询学员
     */
    @Select("Select s.*,c.name clazzName from student as s left join clazz as c on s.clazz_id = c.id where s.id=#{id}")
    Student getById(Integer id);

    /**
     * 修改学员信息
     */
    void updateById(Student student);

    /**
     * 批量删除学员基本信息
     * */
    void deleteByIds(List<Integer> ids);

    /**
     * 修改学员的违纪数据信息
     */
    @Update("update student " +
            "set violation_count = violation_count + 1, " +
            "    violation_score = violation_score + #{score} " +
            "where id = #{id};")
    void updateViolation(Integer id,Integer score);

    /**
     * 统计各个班级的学生人数
     * */
    @MapKey("name")
    List<Map<String,Object>> countStudentClazzData();

    /**
     * 统计学员的学历信息
     * */
    @MapKey("name")
    List<Map> countStudentDegreeData();



}
