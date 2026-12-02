package com.sai.spring_mvc.Controller;

import com.sai.spring_mvc.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class StudentController {
    @PostMapping("/addStudent")
    public ModelAndView addStudent(Student student){
        ModelAndView mv = new ModelAndView();
//        mv.addObject("student",student);
        mv.setViewName("student");
        return mv;
    }
    @GetMapping("/studentMain")
    public String studentMain(){

        return "studentMain";
    }
}
