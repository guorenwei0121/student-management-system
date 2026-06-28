package com.qianfeng.openapi.web.master.service;

import com.github.pagehelper.PageInfo;
import com.qianfeng.openapi.web.master.pojo.StudentInfo;
import org.springframework.stereotype.Service;

@Service("StudentInfoService")
public interface StudentInfoService {

    PageInfo<StudentInfo> getStudentInfoList(StudentInfo studentInfo,Integer page, Integer pageSize);

    void addStudentInfo(StudentInfo studentInfo);

    void deleteStudentInfo(int[] ids);

    void updateStudentInfo(StudentInfo studentInfo);

}
