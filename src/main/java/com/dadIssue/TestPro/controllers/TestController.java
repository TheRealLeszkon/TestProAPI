package com.dadIssue.TestPro.controllers;

import com.dadIssue.TestPro.TestService;
import com.dadIssue.TestPro.domain.Test;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tests")
@RequiredArgsConstructor
public class TestController {
    private final TestService testService;
    @PostMapping
    public Test newTest(@RequestBody Test test){
        return testService.addNewTest(test);
    }

    @GetMapping //TODO create draft and public gets
    public List<Test> getAllTests(){
        return testService.getAllTests();
    }
}
