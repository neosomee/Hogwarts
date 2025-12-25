package com.example.hogwarts.demo.controller;

import com.example.hogwarts.demo.model.Student;
import com.example.hogwarts.demo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;


@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{id}") // GET http://localhost:8080/students/23
    public ResponseEntity<Student> getBookInfo(@PathVariable Long id) {
        Student student = studentService.findStudent(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @GetMapping  // GET http://localhost:8080/students
    public ResponseEntity<Collection<Student>> getAllBooks() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping()  // POST http://localhost:8080/students
    public Student createStudent(@RequestBody Student book) {
        return studentService.createStudent(book);
    }

    @PutMapping  // PUT http://localhost:8080/students
    public ResponseEntity<Student> editStudent(@RequestBody Student book) {
        Student foundStudent = studentService.editStudent(book);
        if (foundStudent == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(foundStudent);
    }

    @DeleteMapping("/{id}")  // DELETE http://localhost:8080/students/23
    public ResponseEntity deleteBook(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }
}
