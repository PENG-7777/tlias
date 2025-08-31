package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ClazzMapper {

    /**
     * 新增班级
     */
    @Insert("insert into clazz values (null,#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{status},#{createTime},#{updateTime})")
    void add(Clazz clazz);

    /**
     * 按条件查询班级信息
     */
    List<Clazz> list(ClazzQueryParam clazzQueryParam);


    /**
     * 删除班级
     * */
    @Delete("delete from clazz where id=#{id}")
    void deleteById(Integer id);


    /**
     * 更新班级信息--查询回显
     * */
    @Select("select * from clazz where id=#{id}")
    Clazz getInfo(Integer id);

    /**
     * 更新班级信息
     * */
    @Update("update clazz set name=#{name},room=#{room},begin_date=#{beginDate}," +
            "end_date=#{endDate},master_id=#{masterId},subject=#{subject},status=#{status},create_time=#{createTime},update_time=#{updateTime}" +
            " where id =#{id}")
    void update(Clazz clazz);

    /**
     * 查询所有班级（用于添加学员信息时展示）
     * */
    @Select("select * from clazz")
    List<Clazz> getAll();

    /**
     * 根据班级id计算学生人数
     * */
    Integer countStudentByClazzId(Integer clazzId);
}
