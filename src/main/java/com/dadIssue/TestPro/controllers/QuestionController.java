package com.dadIssue.TestPro.controllers;

import com.dadIssue.TestPro.TestService;
import com.dadIssue.TestPro.domain.Question;
import com.dadIssue.TestPro.domain.Test;
import com.dadIssue.TestPro.dtos.createQuestionRequest;
import com.dadIssue.TestPro.services.QuestionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;
    private final TestService testService;
    @PostMapping
    public Question newQuestion(@RequestBody createQuestionRequest questionRequest){
        log.info(" Create Question Test ID -> {}",questionRequest.getTestId());
        if(questionRequest.getTestId()==null){
            throw new IllegalArgumentException("~~~The Specific Test Id must be provided to add new Question!~~~");
        }
        Test test = testService.getTestById(questionRequest.getTestId());
        log.info("Test object fetched -> {}",test.getTitle());
        Question question = Question.builder()
                .textDesc(questionRequest.getTextDesc())
                .answer(questionRequest.getAnswer())
                .choices(questionRequest.getChoices())
                .test(test)
                .build();
        log.info("Question Creation Successful!");
        log.info("\n desc: {}\n answer:{}\n choices:{}",question.getTextDesc(),question.getAnswer(),question.getChoices());
        return questionService.addNewQuestion(question);
    }
    @GetMapping
    public List<Question> getAllQuestions(){
        return questionService.getAllQuestions();
    }
}
