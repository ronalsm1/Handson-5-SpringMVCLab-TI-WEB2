package com.example.springmvclab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello", "Hello Ronald from about page");
        model.addAttribute("tempatTanggalLahir", "Bandung, 17 Desember 2005");
        model.addAttribute("alamat", "Bandung, Indonesia");
        model.addAttribute("email", "ronalmanurung25@gmail.com");
        model.addAttribute("noTelepon", "0895381840044");
        model.addAttribute("pendidikan", "Mahasiswa - S1 Teknik Informatika");
        model.addAttribute("hobi", "Memotret langit dan lingkungan sekitar, Bermain Game");
        model.addAttribute("technologies", List.of("Spring Boot", "Thymeleaf", "Bootstrap 5", "Java 25"));
        return "about";
    }
}