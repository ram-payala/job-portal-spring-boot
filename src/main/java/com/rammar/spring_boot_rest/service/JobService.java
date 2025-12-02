package com.rammar.spring_boot_rest.service;

import com.rammar.spring_boot_rest.model.JobPost;
import com.rammar.spring_boot_rest.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo repo;
    public void addJob(JobPost jobPost){
        repo.save(jobPost);
    }

    public List<JobPost> getAllJobs(){
        return repo.findAll();
    }

    public JobPost getJob(int postId) {
        return repo.findById(postId).orElse(new JobPost());
    }

    public void updateJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void deleteJob(int postId) {
        repo.deleteById(postId);
    }

    public void load() {
        List<JobPost> allJobs = new ArrayList<>(Arrays.asList(
        new JobPost(1,"Java Dev", "Experience in Java", 2, Arrays.asList("Java", "SQL")),
        new JobPost(2,"Python Dev", "Experience in Python", 3, Arrays.asList("Python", "Docker")),
        new JobPost(3,"GoLang Dev", "Experience in Golang", 4, Arrays.asList("Golang", "Docker")),
        new JobPost(4,"Android Dev", "Experience in Android", 2, Arrays.asList("Android", "MobileApp")),
        new JobPost(5,"IOS Dev", "Experience in IOS", 4, Arrays.asList("IOS", "MobileApp"))
        ));

        repo.saveAll(allJobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostDescContainingOrPostProfileContaining(keyword, keyword);
    }
}
