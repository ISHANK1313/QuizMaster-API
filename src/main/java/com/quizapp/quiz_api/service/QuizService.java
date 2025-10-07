package com.quizapp.quiz_api.service;


import com.quizapp.quiz_api.entity.Category;
import com.quizapp.quiz_api.entity.ProblemTable;
import com.quizapp.quiz_api.repository.CategoryRepo;
import com.quizapp.quiz_api.repository.ProblemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private ProblemRepo problemRepo;

    public Category postCategory(Category category){
        categoryRepo.save(category);
        return category;
    }
    public List<Category> getAllCategory(){

        return  categoryRepo.findAll();
    }

    public ProblemTable postProblem(ProblemTable table) {
        // Fetch the actual category from database
        if (table.getCategory() != null && table.getCategory().getId() > 0) {
            Category category = categoryRepo.findById(table.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            table.setCategory(category);
        }

        return problemRepo.save(table);
    }
    @Transactional
    public List<ProblemTable> getProblemByCategoryName(String categoryName){
       return  problemRepo.findByCategoryCategory(categoryName);
    }

    public List<ProblemTable> getAllProblem(){
        return problemRepo.findAll();
    }
    public Optional<ProblemTable> getProblemById(int id){
       return  problemRepo.findById(id);
    }

}
