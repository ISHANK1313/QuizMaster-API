package com.quizapp.quiz_api.controller;

import com.quizapp.quiz_api.Question;
import com.quizapp.quiz_api.entity.Category;
import com.quizapp.quiz_api.entity.ProblemTable;
import com.quizapp.quiz_api.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class QuizController {


    @Autowired
    private QuizService service;

    @PostMapping("/api/category")
    public ResponseEntity<?> postCategory(@RequestBody Category category) {
        Category cat = service.postCategory(category);
        return ResponseEntity.ok(cat);
    }

    @GetMapping("/api/quizzes")
    public List<Category> getAllCategories() {
        return service.getAllCategory();

    }

    @GetMapping("/api/quiz/{name}")
    public List<Question> getAllQuestionByName(@PathVariable String name) {
        List<ProblemTable> tables = service.getProblemByCategoryName(name);
        List<Question> qs = new ArrayList<>();
        for (int i = 0; i < tables.size(); i++) {

            Question q = new Question();
            q.setProblem(tables.get(i).getQuestion());
            q.setRightIndex(tables.get(i).getRightIndex());
            String[] option = {tables.get(i).getOption1(), tables.get(i).getOption2(), tables.get(i).getOption3(), tables.get(i).getOption4()};
            q.setOptions(option);
            qs.add(q);
        }
        return qs;
    }
    @PostMapping("/api/problem")
    public ResponseEntity<?> postProblem(@RequestBody ProblemTable table){
        ProblemTable t= service.postProblem(table);
        return ResponseEntity.ok(t);
    }

    @GetMapping("/api/problem")
    public List<ProblemTable> getAllQuestion(){
        return service.getAllProblem();
    }
    @GetMapping("/api/problem/{id}")
    public Optional<ProblemTable> getQuestionById(@PathVariable int id){
        return service.getProblemById(id);
    }
}