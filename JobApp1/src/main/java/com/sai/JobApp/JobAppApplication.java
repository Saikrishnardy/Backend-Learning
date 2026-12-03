package com.sai.JobApp;

import com.sai.JobApp.model.JobPost;
import com.sai.JobApp.repo.JobRepo;
import com.sai.JobApp.service.JobService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JobAppApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(JobAppApplication.class, args);
		JobService jobService = context.getBean(JobService.class);
		System.out.println(jobService.getAllJobs());
	}

}
