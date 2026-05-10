package com.seafood.buffet_management.controller;

//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class TestController {
//
//    @GetMapping("/test")
//    public String test() {
//        return "Kết nối thành công! Postman đã thấy Java 26.";
//    }
//}


import org.springframework.stereotype.Controller; // Lưu ý: Dùng @Controller, KHÔNG dùng @RestController
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

    @GetMapping("/welcome")
    public String welcomePage(Model model) {
        // Gửi dữ liệu sang HTML với tên biến là "message"
        model.addAttribute("message", "Thymeleaf đã kết nối thành công!");

        // Trả về đúng tên file HTML (không cần đuôi .html)
        return "index";
    }
}



