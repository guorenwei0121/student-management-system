package com.qianfeng.openapi.web.master.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qianfeng.openapi.web.master.mapper.ClassInfoMapper;
import com.qianfeng.openapi.web.master.pojo.ClassInfo;
import com.qianfeng.openapi.web.master.service.ClassInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ClassInfoServiceImpl implements ClassInfoService {
    @Autowired
    private ClassInfoMapper classInfoMapper;

    @Override
    public PageInfo<ClassInfo> getClassInfoList(ClassInfo classInfo, Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        return new PageInfo<>(classInfoMapper.getClassInfoList(classInfo));
    }

    @Override
    public void addClassInfo(ClassInfo classInfo) {
        classInfoMapper.addClassInfo(classInfo);
    }

    @Override
    public void deleteClassInfo(int[] ids) {
        for(int id : ids){
            classInfoMapper.deleteClassInfo(id);
        }
    }

    @Override
    public void updateClassInfo(ClassInfo classInfo) {
        classInfoMapper.updateClassInfo(classInfo);
    }
}
