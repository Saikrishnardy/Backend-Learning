package com.sai.security;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {
    @GetMapping("hello")
    public String hello(HttpServletRequest request) {

        return "Hello World"+request.getSession().getId();

    }
    @GetMapping("about")
    public String About(HttpServletRequest request) {
        return "Sai eng"+request.getSession().getId();
    }
}
