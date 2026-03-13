package com.example.demo.controller;

import com.example.demo.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final SupplierService supplierService;

    @Autowired
    public LoginController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/check")
    public String login(@RequestParam String username, @RequestParam String password, Model model) {
        boolean isLogin = supplierService.login(username, password);
        if (isLogin) {
            model.addAttribute("message", "登录成功！");
            model.addAttribute("suppliers", supplierService.findAll());
            return "success";
        } else {
            model.addAttribute("error", "用户名或密码错误");
            return "index";
        }
    }
}