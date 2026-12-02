package com.sai.JobApp;

import com.sai.JobApp.model.JobPost;
import com.sai.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class JobController {
    @Autowired
    private JobService  jobService;
    @GetMapping({"/","home"})
    public String home(){
        return "home";
    }
    @GetMapping("addjob")
    public String addJob(){
        return "addjob";
    }
    @PostMapping("handleForm")
    public ModelAndView handleForm(JobPost jobPost){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("success");
        mv.addObject("jobPost",jobPost);
        jobService.addJob(jobPost);

        return mv;

    }
//    @GetMapping("viewalljobs")
//    public ModelAndView viewAllJobs(){
//        ModelAndView mv = new ModelAndView();
//        List<JobPost> jobPosts=jobService.getAllJobs();
//        mv.setViewName("viewalljobs");
//        mv.addObject("jobPosts",jobPosts);
//       // System.out.println(jobPosts);
//        return mv;
//    }
    @GetMapping("/viewalljobs")
    public ModelAndView viewAllJobs() {

        List<JobPost> jobPosts = jobService.getAllJobs();

        System.out.println("Controller received: " + jobPosts);

        if (jobPosts != null) {
            System.out.println("Number of jobs: " + jobPosts.size());
        }

        ModelAndView mv = new ModelAndView("viewalljobs");
        mv.addObject("jobPosts", jobPosts);

        return mv;
    }

//    @PostMapping("handleForm")
//    public String handleForm(){
//
//        return "success";
//
//    }
}
