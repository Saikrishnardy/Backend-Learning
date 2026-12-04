package com.sai.JobApp.repo;

import com.sai.JobApp.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

    List<JobPost> findByPostProfileContainingOrPostDescContainingIgnoreCase(String keyWord, String keyWord1);

}
//    private final List<JobPost> jobs = new ArrayList<>(Arrays.asList(
//
//            new JobPost(
//                    1,
//                    "Java Developer",
//                    "Must have good experience in Core Java and Advanced Java",
//                    2,
//                    List.of("Core Java", "Spring Boot", "Hibernate")
//            ),
//
//            new JobPost(
//                    2,
//                    "Frontend Developer",
//                    "Experience in building responsive web applications using React",
//                    3,
//                    List.of("HTML", "CSS", "JavaScript", "React")
//            ),
//
//            new JobPost(
//                    3,
//                    "Data Scientist",
//                    "Strong background in machine learning and data analysis",
//                    4,
//                    List.of("Python", "Machine Learning", "Data Analysis")
//            ),new JobPost(
//                    4,
//                    "Backend Developer",
//                    "Experience in developing scalable REST APIs and microservices",
//                    3,
//                    List.of("Java", "Spring Boot", "REST API", "MySQL")
//            ),
//
//            new JobPost(
//                    5,
//                    "Python Developer",
//                    "Strong knowledge of Python programming and backend development",
//                    2,
//                    List.of("Python", "Django", "Flask", "PostgreSQL")
//            ),
//
//            new JobPost(
//                    6,
//                    "Full Stack Developer",
//                    "Experience building complete web applications using frontend and backend technologies",
//                    3,
//                    List.of("Java", "React", "Spring Boot", "MySQL")
//            ),
//
//            new JobPost(
//                    7,
//                    "DevOps Engineer",
//                    "Experience in CI/CD pipelines, automation and cloud infrastructure",
//                    4,
//                    List.of("Docker", "Kubernetes", "Jenkins", "AWS")
//            ),
//
//            new JobPost(
//                    8,
//                    "Cloud Engineer",
//                    "Experience deploying and managing cloud-based applications",
//                    3,
//                    List.of("AWS", "Azure", "Docker", "Linux")
//            ),
//
//            new JobPost(
//                    9,
//                    "Machine Learning Engineer",
//                    "Experience developing machine learning models and deploying AI solutions",
//                    3,
//                    List.of("Python", "TensorFlow", "PyTorch", "Scikit-learn")
//            ),
//
//            new JobPost(
//                    10,
//                    "Android Developer",
//                    "Experience developing Android applications and integrating REST APIs",
//                    2,
//                    List.of("Java", "Kotlin", "Android Studio", "Firebase")
//            ),
//
//            new JobPost(
//                    11,
//                    "Database Administrator",
//                    "Experience managing relational databases, performance tuning and backups",
//                    4,
//                    List.of("MySQL", "PostgreSQL", "Oracle", "SQL")
//            ),
//
//            new JobPost(
//                    12,
//                    "Software Test Engineer",
//                    "Experience in automation testing and software quality assurance",
//                    2,
//                    List.of("Selenium", "Java", "JUnit", "Postman")
//            ),
//
//            new JobPost(
//                    13,
//                    "Cybersecurity Engineer",
//                    "Knowledge of application security, vulnerability assessment and network security",
//                    3,
//                    List.of("Python", "Linux", "Networking", "OWASP")
//            )
//
//
//    ));
//
////    public List<JobPost> getAllJobs() {
////        return jobs;
////    }
////
////    public void addJob(JobPost job) {
////        jobs.add(job);
////    }
//public List<JobPost> getAllJobs() {
//
//    System.out.println("Repository size: " + jobs.size());
//    System.out.println("Repository data: " + jobs);
//
//    return jobs;
//}
//
//    public void addJob(JobPost job) {
//        jobs.add(job);
//    }
//
//    public JobPost getJob(int i) {
//    for(JobPost job : jobs) {
//        if(job.getPostId() == i) {
//            return job;
//        }
//    }
//    return null;
//    }
//
//    public void updateJob(JobPost jobPost) {
//    for(JobPost job : jobs) {
//        if(job.getPostId() == jobPost.getPostId()) {
//            job.setPostId(jobPost.getPostId());
//            job.setPostDesc(jobPost.getPostDesc());
//            job.setPostProfile(jobPost.getPostProfile());
//            job.setPostTechStack(jobPost.getPostTechStack());
//            job.setReqExperience(jobPost.getReqExperience());
//        }
//    }
//    }
//
//    public void deleteJob(int postId) {
//     jobs.remove(postId);
//    }
