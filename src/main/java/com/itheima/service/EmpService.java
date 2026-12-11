package com.itheima.service;

import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;

import java.time.LocalDate;

public interface EmpService {
    PageResult page(EmpQueryParam empQueryParam);
}