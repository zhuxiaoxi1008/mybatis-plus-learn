package com.sso.s3.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sso.s3.entity.User;
import com.sso.s3.service.UserService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("save")
    public Boolean save(@RequestBody User user) {
        return userService.save(user);
    }

    @PostMapping("saveBatch")
    public Boolean saveBatch(@RequestBody List<User> users) {
        return userService.saveBatch(users, 1000);
    }
    
    
    @PostMapping("saveOrUpdate")
    public Boolean postMethodName(@RequestBody User user) {
        return userService.saveOrUpdate(user);
    }
 
    @PostMapping("remove/{id}")
    public Boolean remove(@PathVariable Long id) {
        return userService.removeById(id);
    }

    @PostMapping("update")
    public Boolean update(@RequestBody User user) {
        return userService.updateById(user);
    }

    @GetMapping("get/{id}")
    public User get(@PathVariable Long id) {
        return userService.getById(id);
    }
    
    @GetMapping("getOne")
    public User getOne() {
        return userService.getOne(
            new LambdaQueryWrapper<User>().eq(User::getName, "test"),
            false   // 有多条也只返回第一条，不抛异常
        );

    }

    @GetMapping("list")
    public List<User> list() {
        return userService.list();
    }

    @GetMapping("list/map")
    public List<User> listmap() {
        var map = new HashMap<String, Object>();
        map.put("name", "test");
        return userService.listByMap(map);
    }

    @PostMapping("list/page")
    public Map page(int current, int size) {
       IPage<User> userPage = userService.page(new Page<>(current, size));
        return Map.of(
            "list", userPage.getRecords(),
            "total", userPage.getTotal(),
            "pages", userPage.getPages(),
            "current", userPage.getCurrent()  // ★ 实际查询的页码
        );
    }

    @GetMapping("count")
    public int count() {
        Long l = Long.valueOf(userService.count());
        return l.intValue();
    }
    
    


}
