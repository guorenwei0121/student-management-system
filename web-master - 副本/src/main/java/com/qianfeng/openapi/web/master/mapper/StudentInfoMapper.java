package com.qianfeng.openapi.web.master.mapper;

import com.qianfeng.openapi.web.master.pojo.AdminUser;
import com.qianfeng.openapi.web.master.pojo.StudentInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


public interface StudentInfoMapper {
    List<StudentInfo> getStudentInfoList(StudentInfo studentInfo);

    void addStudentInfo(StudentInfo studentInfo);

    void deleteStudentInfo(Integer id);

    void updateStudentInfo(StudentInfo studentInfo);

}
