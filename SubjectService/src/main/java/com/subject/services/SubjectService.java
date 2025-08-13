package com.subject.services;

import com.subject.entities.Subject;

import java.util.List;

public interface SubjectService {
    Subject addSubject(Subject subject);
    List<Subject> getSubjects();
    Subject getSubjectById(Long id);
    List<Subject> getSubjectOfUser(Long userId);
}
