package net.javaguides.springboot_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HelloController {

    @GetMapping
    public String hello() {
        return ("hello word");
    }
    @GetMapping("/news")
    public String news() {
        return "Parliament Budget Session Day 5 LIVE: Lok Sabha adjourned till 2 p.m. amidst Opposition uproar; Govt. will provide details of India-U.S. trade deal today, J.P.!";
    }
    @GetMapping("/college")
    public String news2() {
        return "my college name is ABC college";
    }
}
