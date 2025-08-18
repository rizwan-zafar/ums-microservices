package com.subject.services.Impl;

import com.subject.entities.Subject;
import com.subject.repository.SubjectRepository;
import com.subject.services.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {
    private final SubjectRepository subjectRepository;

    @Override
    public Subject addSubject(Subject subject) {
        System.out.println("------------"+subject);
        return subjectRepository.save(subject);
    }

    @Override
    public List<Subject> getSubjects() {
        return subjectRepository.findAll();
    }

    @Override
    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id).orElse(null);
    }

    @Override
    public List<Subject> getSubjectOfUser(@PathVariable Long userId){
        return subjectRepository.findByUserId(userId);
    }
}



