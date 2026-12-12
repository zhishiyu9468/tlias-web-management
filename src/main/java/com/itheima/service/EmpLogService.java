package com.itheima.service;

import com.itheima.pojo.EmpLog;
import org.springframework.stereotype.Service;

public interface EmpLogService {
        //记录新增员工日志
    public void insertLog(EmpLog empLog);
}