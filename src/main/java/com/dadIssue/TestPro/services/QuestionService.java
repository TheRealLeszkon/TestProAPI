package com.dadIssue.TestPro.services;

import com.dadIssue.TestPro.domain.Question;
import com.dadIssue.TestPro.repositories.QuestionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {
    private final QuestionRepo questionRepo;

    public Question addNewQuestion(Question question){
        return questionRepo.save(question);
    }
    //TODO Make it test specific later
    public List<Question> getAllQuestions(){
        return questionRepo.findAll();
    }
}
