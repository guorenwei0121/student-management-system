package com.qianfeng.openapi.web.master.service;

import com.github.pagehelper.PageInfo;
import com.qianfeng.openapi.web.master.pojo.ClassInfo;
import org.springframework.stereotype.Service;


@Service("ClassInfoService")
public interface ClassInfoService {

    PageInfo<ClassInfo> getClassInfoList(ClassInfo classInfo, Integer page, Integer pageSize);

    void addClassInfo(ClassInfo classInfo);

    void deleteClassInfo(int[] ids);

    void updateClassInfo(ClassInfo classInfo);
}
