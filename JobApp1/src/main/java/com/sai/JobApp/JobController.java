package com.sai.JobApp;

import com.sai.JobApp.model.JobPost;
import com.sai.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin
public class JobController {
    @Autowired
    private JobService jobService;
    @GetMapping("jobPost")
    public List<JobPost> getAllJobs() {
        List<JobPost> jobPosts = jobService.getAllJobs();
        return jobPosts;
    }
    @GetMapping("jobPost/{postId}")
    public JobPost getJob(@PathVariable("postId") int postId) {
     return jobService.getJob(postId);
    }
    @PostMapping("jobPost")
    public JobPost addJob(@RequestBody JobPost jobPost) {
        System.out.println(jobPost);
        jobService.addJob(jobPost);
        return jobService.getJob(jobPost.getPostId());
    }
    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost) {
        jobService.updateJob(jobPost);
        return jobService.getJob(jobPost.getPostId());
    }
    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable("postId") int postId) {
        jobService.deleteJob(postId);
        return "deleted";
    }
    @GetMapping("load")
    public String load() {
        jobService.load();
        return "success";
    }
}