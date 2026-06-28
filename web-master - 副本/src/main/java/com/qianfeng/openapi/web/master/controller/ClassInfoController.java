package com.qianfeng.openapi.web.master.controller;

import com.github.pagehelper.PageInfo;
import com.qianfeng.openapi.web.master.bean.AjaxMessage;
import com.qianfeng.openapi.web.master.bean.TableData;
import com.qianfeng.openapi.web.master.pojo.ClassInfo;
import com.qianfeng.openapi.web.master.service.ClassInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 班级管理
 */
@RestController
@RequestMapping("/sys/classInfo")
public class ClassInfoController {

    @Autowired
    ClassInfoService classInfoService;

    @RequestMapping( "/table")
    public TableData table(ClassInfo classInfo, Integer page, Integer limit) {
        PageInfo<ClassInfo> pageInfo = classInfoService.getClassInfoList(classInfo,page,limit);
        return new TableData(pageInfo.getTotal(), pageInfo.getList());
    }

    @RequestMapping( "/add")
    public AjaxMessage add(ClassInfo classInfo) {
        try {
            classInfoService.addClassInfo(classInfo);
            return new AjaxMessage(true, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AjaxMessage(false, "添加失败");
    }

    @RequestMapping( "/update")
    public AjaxMessage update(ClassInfo classInfo) {
        try {
            classInfoService.updateClassInfo(classInfo);
            return new AjaxMessage(true, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AjaxMessage(false, "修改失败");
    }

    @RequestMapping( "/del")
    public AjaxMessage delete(int[] ids) {
        try {
            classInfoService.deleteClassInfo(ids);
            return new AjaxMessage(true, "删除成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AjaxMessage(false, "删除失败");
    }
}
