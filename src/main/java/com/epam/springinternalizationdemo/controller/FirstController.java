package com.epam.springinternalizationdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FirstController {

    @GetMapping("/international")
    public String testHandlerMap(Model model){
        model.addAttribute("name","shasank");
        return "index";
    }
}
