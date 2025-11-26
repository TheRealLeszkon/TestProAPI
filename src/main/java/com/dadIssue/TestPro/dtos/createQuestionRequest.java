package com.dadIssue.TestPro.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class createQuestionRequest {
    private String textDesc;
    private String answer;
    private List<String> choices;
    private Integer testId;
}
