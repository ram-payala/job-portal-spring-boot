package com.rammar.spring_boot_rest.repo;

import com.rammar.spring_boot_rest.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

    public List<JobPost> findByPostDescContainingOrPostProfileContaining(String postDesc, String postProfile);
}

//List<JobPost> allJobs = new ArrayList<>(Arrays.asList(
//        new JobPost(1,"Java Dev", "Experience in Java", 2, Arrays.asList("Java", "SQL")),
//        new JobPost(2,"Python Dev", "Experience in Python", 3, Arrays.asList("Python", "Docker")),
//        new JobPost(3,"GoLang Dev", "Experience in Golang", 4, Arrays.asList("Golang", "Docker")),
//        new JobPost(4,"Android Dev", "Experience in Android", 4, Arrays.asList("Android", "MobileApp")),
//        new JobPost(5,"IOS Dev", "Experience in IOS", 4, Arrays.asList("IOS", "MobileApp"))
//));
//
//public void addJob(JobPost jobPost){
//    allJobs.add(jobPost);
//    System.out.println(allJobs);
//}
//
//public List<JobPost> getAllJobs(){
//    return allJobs;
//}
//
//public JobPost getJob(int postId) {
//    for(JobPost job : allJobs){
//        if(job.getPostId() == postId)
//            return job;
//    }
//    return null;
//}
//
//public void updateJob(JobPost jobPost) {
//    for(JobPost jobPost1 : allJobs){
//        if(jobPost1.getPostId() == jobPost.getPostId()){
//            jobPost1.setPostProfile(jobPost.getPostProfile());
//            jobPost1.setPostDesc(jobPost.getPostDesc());
//            jobPost1.setPostTechStack(jobPost.getPostTechStack());
//            jobPost1.setReqExperience(jobPost.getReqExperience());
//        }
//    }
//}
//
//public void deleteJob(int postId) {
//    for(JobPost job : allJobs){
//        if(job.getPostId() == postId)
//            allJobs.remove(job);
//    }
//}
