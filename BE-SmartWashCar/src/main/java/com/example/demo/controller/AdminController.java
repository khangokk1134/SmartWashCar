package com.example.demo.controller;

import com.example.demo.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping("/admin/users")
    public String listUsers(Model model) {
        try {
            // Lấy danh sách tài khoản từ database
            var allAccounts = accountRepository.findAll();
            
            // Đóng gói data ném sang cho file HTML
            model.addAttribute("danhSachUser", allAccounts);
            
            // Trả về đúng tên file users (không có đuôi .html)
            return "users";
        } catch (Exception e) {
            // Nếu có lỗi ngầm, dòng này sẽ in ra màn hình Terminal để mình bắt bệnh
            e.printStackTrace();
            return "error";
        }
    }
}