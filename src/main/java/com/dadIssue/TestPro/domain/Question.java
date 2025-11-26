package com.dadIssue.TestPro.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "questions")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String textDesc;
    @Column(nullable = false)
    private String answer;
    private List<String> choices;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_id_fk")
    @JsonIgnore
    private Test test;
}
