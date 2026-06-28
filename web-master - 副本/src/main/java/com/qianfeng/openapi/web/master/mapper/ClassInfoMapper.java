package com.qianfeng.openapi.web.master.mapper;

import com.qianfeng.openapi.web.master.pojo.ClassInfo;

import java.util.List;

public interface ClassInfoMapper {
    List<ClassInfo> getClassInfoList(ClassInfo classInfo);

    void addClassInfo(ClassInfo classInfo);

    void deleteClassInfo(Integer id);

    void updateClassInfo(ClassInfo classInfo);
}
