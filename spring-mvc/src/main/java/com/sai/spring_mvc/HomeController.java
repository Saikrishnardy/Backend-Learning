package com.sai.spring_mvc;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;

import java.net.http.HttpRequest;

@Controller

public class HomeController {
    @RequestMapping("/")
    public String home(){

        System.out.println("home");
        return "index.jsp";
    }
    @PostMapping("/add")
    public String add(HttpServletRequest request){
       int num1= Integer.parseInt(request.getParameter("num1"));
       int num2= Integer.parseInt(request.getParameter("num2"));
       int result= num1+num2;
        HttpSession session = request.getSession();

       session.setAttribute("result",result);
        return "add.jsp";
    }



}
