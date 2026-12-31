package com.sso.s3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sso.s3.entity.Student;
import com.sso.s3.service.StudentService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("student")
public class StudentController {

    private final StudentService studentService;

    @PostMapping("save")
    public Boolean save(@RequestBody Student student) {
        return studentService.save(student);
    }

    @GetMapping("delete/{id}")
    public Boolean delete(@PathVariable String id) {
        return studentService.removeById(id);
    }

    @PostMapping("update")
    public Boolean update(@RequestBody Student student) {

        boolean ok = studentService.updateById(student);
 
        // ④ 检查行数：0 = 并发冲突（或刚好被删），必须显式处理
        if (!ok) {
            throw new RuntimeException("数据已被他人修改，请刷新后重试");
        }
        return ok;
    }
}
