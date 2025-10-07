package com.quizapp.quiz_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "category")
public class Category {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private int id;

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    @Column(nullable = false,unique = true)
    private String category;

    public List<ProblemTable> getProblems() {
        return problems;
    }

    public void setProblems(List<ProblemTable> problems) {
        this.problems = problems;
    }

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "category",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<ProblemTable> problems;


}
