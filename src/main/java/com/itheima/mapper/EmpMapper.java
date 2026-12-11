package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {
    @Select("select e.*,d.name as deptName from emp e left join dept d on e.dept_id=d.id")
    List<Emp> listAll();

    @Select("Select count(*) from emp e left join dept d on e.dept_id=d.id")
    Long count();

   public List<Emp> list(EmpQueryParam empQueryParam);
}