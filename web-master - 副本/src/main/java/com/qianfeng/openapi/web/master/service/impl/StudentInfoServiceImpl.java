package com.qianfeng.openapi.web.master.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qianfeng.openapi.web.master.mapper.StudentInfoMapper;
import com.qianfeng.openapi.web.master.pojo.StudentInfo;
import com.qianfeng.openapi.web.master.service.StudentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentInfoServiceImpl implements StudentInfoService {
    @Autowired
    private StudentInfoMapper studentInfoMapper;

    @Override
    public PageInfo<StudentInfo> getStudentInfoList(StudentInfo studentInfo, Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        System.out.println(studentInfoMapper.getStudentInfoList(studentInfo).size());
        return new PageInfo<>(studentInfoMapper.getStudentInfoList(studentInfo));
    }

    @Override
    public void addStudentInfo(StudentInfo studentInfo) {
        studentInfoMapper.addStudentInfo(studentInfo);
    }

    @Override
    public void deleteStudentInfo(int[] ids) {
        for(int id : ids){
            studentInfoMapper.deleteStudentInfo(id);
        }
    }

    @Override
    public void updateStudentInfo(StudentInfo studentInfo) {
        studentInfoMapper.updateStudentInfo(studentInfo);
    }
}
