package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    @Autowired
    private DeptService deptServiceImpl;

    @GetMapping()
    public Result list(){
        log.info("查询部门列表");
        List<Dept> deptList=deptServiceImpl.findAll();
        return Result.success(deptList);
    }

    @DeleteMapping
    public Result deleteById(@RequestParam("id") Integer id){
        log.info("根据id删除部门,id:{}",id);
        deptServiceImpl.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result save(@RequestBody Dept dept){
        log.info("新增部门,dept:{}",dept);
        deptServiceImpl.save(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable("id") Integer id){
        log.info("根据id查询部门,id:{}",id);
        Dept dept=deptServiceImpl.getById(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("修改部门,dept:{}",dept);
        deptServiceImpl.update(dept);
        return Result.success();
    }
}
