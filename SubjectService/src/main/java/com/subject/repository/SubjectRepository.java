package com.subject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.subject.entities.Subject;

import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject,Long> {
    List<Subject> findByUserId(Long userId);
}
