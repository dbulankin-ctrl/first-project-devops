package com.first.project.service;

import com.first.project.repo.StudentRepository;
import com.first.project.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    StudentRepository repository;

    public Iterable<Student> all() {
        return repository.findAll();
    }

    public Optional<Student> findById(Long id) {
        return repository.findById(id);
    }

    public Student save(Student student) {
        return (Student) repository.save(student);
    }

    public void delete(Student student) {
        repository.delete(student);
    }
}