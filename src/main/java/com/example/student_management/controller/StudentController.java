package com.example.student_management.controller;


import com.example.student_management.entity.Student;
import com.example.student_management.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    //Add Student

    @PostMapping
    public ResponseEntity<Student> addStudent(
            @Valid @RequestBody Student student){

        Student savedStudent = studentService.addStudent(student);

        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    //Get ALl students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> students =  studentService.getAllStudents();

        return ResponseEntity.ok(students);
    }

    //Get Student By ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id){
      Student student = studentService.getStudentById(id);

      return ResponseEntity.ok(student);
    }

    //Update Student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                 @Valid @RequestBody Student student){
       Student updatedStudent = studentService.updateStudent(id, student);

       return ResponseEntity.ok(updatedStudent);
    }

    //Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }
}
