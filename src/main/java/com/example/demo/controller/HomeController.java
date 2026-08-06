package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
     
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "รติมา สวัสดิ์นที");
        model.addAttribute("studentId", "673380055-9");
        return "home"; // ไม่ใช่ path ไฟล์ แค่ "ชื่อ view" เชิงตรรกะเท่านั้น
    }
    @GetMapping("/about")
        public String about(Model model) {
        model.addAttribute("intro", "รติมา สวัสดิ์นที นักศึกษา CS ชั้นปีที่ 3");
        return "about";
    }
}
