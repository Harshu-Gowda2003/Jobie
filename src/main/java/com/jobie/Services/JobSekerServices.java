package com.jobie.Services;

import com.jobie.entity.JobSekerProfile;
import com.jobie.repository.JobSekerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobSekerServices {
    @Autowired
    private JobSekerRepo jobSekerRepo;

    public JobSekerProfile savejobSeeker(JobSekerProfile jobSeerker) {
       return jobSekerRepo.save(jobSeerker);
    }

    public List<JobSekerProfile> getJobSeekers() {
        return jobSekerRepo.findAll();
    }


    public JobSekerProfile putJobSeekerProfile(JobSekerProfile jobSekerProfile, Long id) {
        JobSekerProfile oldJobSekerProfile=jobSekerRepo.findById(id).get();

        oldJobSekerProfile.setUserName(jobSekerProfile.getUserName());
        oldJobSekerProfile.setGender(jobSekerProfile.getGender());
        oldJobSekerProfile.setGender(jobSekerProfile.getGender());
        oldJobSekerProfile.setEducation(jobSekerProfile.getEducation());
        oldJobSekerProfile.setDisabilitytype(jobSekerProfile.getDisabilitytype());
        oldJobSekerProfile.setLocation(jobSekerProfile.getLocation());
        oldJobSekerProfile.setPhone(jobSekerProfile.getPhone());
        oldJobSekerProfile.setSkill(jobSekerProfile.getSkill());
        oldJobSekerProfile.setProfilestatus(jobSekerProfile.getProfilestatus());

        oldJobSekerProfile.setUserId(jobSekerProfile.getUserId());

        return jobSekerRepo.save(oldJobSekerProfile);
    }

    public String deleteProfile(Long id) {
        jobSekerRepo.deleteById(id);
        return "Profile deleted successfully";
    }

}
