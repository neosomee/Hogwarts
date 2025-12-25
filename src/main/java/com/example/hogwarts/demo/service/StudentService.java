package com.example.hogwarts.demo.service;

import com.example.hogwarts.demo.model.Student;

import java.util.Collection;
import java.util.HashMap;

public class StudentService {
    private final HashMap<Long, Student> students = new HashMap<>();
    private long lastId = 0;

    public Student createStudent(Student student) {
        student.setId(++lastId);
        students.put(student.getId(), student);
        return student;
    }

    public Student findStudent(Long id) {
        return students.get(id);
    }

    public Student editStudent(Student student) {
        if (students.containsKey(student.getId())) {
            students.put(student.getId(), student);
            return student;
        }
        return null;
    }

    public void deleteStudent(Long id) {
        students.remove(id);
    }


    public Collection<Student> getAllStudents() {
        return students.values();
    }
}

