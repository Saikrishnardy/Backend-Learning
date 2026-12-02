package com.sai.spring_mvc.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller

public class HomeController {
    @RequestMapping("/")
    public String home(){

        System.out.println("home");
        return "studentMain";
    }
    @PostMapping("/add")
    public ModelAndView add(@RequestParam("num1") int num, @RequestParam("num1") int num1,
                            @RequestParam("num2") int num2) {
//       int num1= Integer.parseInt(request.getParameter("num1"));
//       int num2= Integer.parseInt(request.getParameter("num2"));
        int result= num+num2;
//       session.setAttribute("result",result);
//        model.addAttribute("result",result);
        ModelAndView mv = new ModelAndView();
        mv.addObject("result",result);
        mv.setViewName("add");
        return mv;
    }



}
