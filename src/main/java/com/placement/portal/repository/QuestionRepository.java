package com.placement.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.portal.model.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}