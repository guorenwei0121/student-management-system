package com.qianfeng.openapi.web.master.controller;

import com.github.pagehelper.PageInfo;
import com.qianfeng.openapi.web.master.bean.AjaxMessage;
import com.qianfeng.openapi.web.master.bean.TableData;
import com.qianfeng.openapi.web.master.pojo.StudentInfo;
import com.qianfeng.openapi.web.master.service.StudentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生管理
 */
@RestController
@RequestMapping("/sys/studentInfo")
public class StudentInfoController {

    @Autowired
    private StudentInfoService studentInfoService;

    @RequestMapping( "/table")
    public TableData table(StudentInfo studentInfo, Integer page, Integer limit) {
        System.out.println(studentInfo);

        PageInfo<StudentInfo> pageInfo = studentInfoService.getStudentInfoList(studentInfo,page,limit);
        System.out.println(pageInfo);
        return new TableData(pageInfo.getTotal(), pageInfo.getList());
    }

    @RequestMapping( "/add")
    public AjaxMessage add(StudentInfo studentInfo) {
        try {
            studentInfoService.addStudentInfo(studentInfo);
            return new AjaxMessage(true, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AjaxMessage(false, "添加失败");
    }

    @RequestMapping( "/update")
    public AjaxMessage update(StudentInfo studentInfo) {
        try {
            studentInfoService.updateStudentInfo(studentInfo);
            return new AjaxMessage(true, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AjaxMessage(false, "修改失败");
    }

    @RequestMapping( "/del")
    public AjaxMessage delete(int[] ids) {
        try {
            studentInfoService.deleteStudentInfo(ids);
            return new AjaxMessage(true, "删除成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AjaxMessage(false, "删除失败");
    }
}
