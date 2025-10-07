package com.quizapp.quiz_api.repository;


import com.quizapp.quiz_api.entity.ProblemTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProblemRepo extends JpaRepository<ProblemTable, Integer> {
    List<ProblemTable> findByCategoryCategory(String categoryName);
}