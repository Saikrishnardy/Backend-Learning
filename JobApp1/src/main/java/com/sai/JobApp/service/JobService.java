package com.sai.JobApp.service;

import com.sai.JobApp.model.JobPost;
import com.sai.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
private JobRepo jobRepo;
public void addJob(JobPost jobPost)
{
    jobRepo.addJob(jobPost);
}
public List<JobPost> getAllJobs(){
    return jobRepo.getAllJobs();
}

    public JobPost getJob(int i) {
    return jobRepo.getJob(i);
    }

    public void updateJob(JobPost jobPost) {
    jobRepo.updateJob(jobPost);
    }

    public void deleteJob(int postId) {
    jobRepo.deleteJob(postId);
    }
}
