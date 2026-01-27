package com.jobie.Controller;

import com.jobie.Services.JobSekerServices;
import com.jobie.entity.JobSekerProfile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Jobie")
public class JobSekerController {
    @Autowired
    private JobSekerServices jobSekerServices;

    @GetMapping("/get")
    public ResponseEntity<?> getJobSekerServices() {
        return new ResponseEntity<>(jobSekerServices.getJobSeekers(), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveJobSeekerProfile(@RequestBody JobSekerProfile jobSeerker){
        return new ResponseEntity<>(jobSekerServices.savejobSeeker(jobSeerker),HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCustomer(@RequestBody JobSekerProfile jobSekerProfile,@PathVariable Long id) {
        return new ResponseEntity<>(jobSekerServices.putJobSeekerProfile(jobSekerProfile,id), HttpStatus.CREATED);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteData(@PathVariable Long id) {
        return new ResponseEntity<>(jobSekerServices.deleteProfile(id),HttpStatus.OK);
    }

}
