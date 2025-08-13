package com.subject.controller;

import com.subject.entities.Subject;
import com.subject.services.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subject")
@RequiredArgsConstructor
public class SubjectController {
    private final SubjectService subjectService;
    @GetMapping
    public List<Subject> getSubjects()
    {
        return subjectService.getSubjects();
    }

    @PostMapping
    public Subject addSubjects(@RequestBody Subject subject)
    {
        return subjectService.addSubject(subject);
    }

    @GetMapping("/{id}")
    public Subject getSubjectById(@PathVariable Long id)
    {
        return subjectService.getSubjectById(id);
    }

    @GetMapping("/user/{id}")
    public List <Subject> getSubjectOfUser(@PathVariable Long id)
    {
        return subjectService.getSubjectOfUser(id);
    }
}
