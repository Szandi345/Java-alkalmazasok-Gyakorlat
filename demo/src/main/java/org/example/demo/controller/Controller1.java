package org.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
@Controller
public class Controller1 {
    @GetMapping("dillsz/")
    public String home() {
        return "home";
    }
    @GetMapping("dillsz/user")
    public String userPage() {
        return "user";
    }
    @GetMapping("dillsz/admin")
    public String adminPage() {
        return "admin";
    }
    @GetMapping("dillsz/restful")
    public String restfulPage() {return "rest"; }
}