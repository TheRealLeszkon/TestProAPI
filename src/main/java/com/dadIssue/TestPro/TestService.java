package com.dadIssue.TestPro;

import com.dadIssue.TestPro.domain.Test;
import com.dadIssue.TestPro.repositories.TestRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TestService {
    private final TestRepo testRepo;
    public Test addNewTest(Test test){
        return testRepo.save(test);
    }
    public List<Test> getAllTests(){
        return testRepo.findAll();
    }
    public Test getTestById(Integer id){
        return testRepo.findById(id).orElseThrow(() ->new EntityNotFoundException("~~~There is no such test in DB!~~~"));
    }
}
