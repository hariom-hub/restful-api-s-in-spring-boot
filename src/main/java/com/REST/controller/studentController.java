package com.REST.controller;

import com.REST.dto.AddStudentDto;
import com.REST.dto.Studentdto;
import com.REST.service.StudentService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.*;

@RestController
@Controller
//@RequestMapping("/students")

//@RequiredArgsConstructor
//@AllArgsConstructor

    // constructor injection

public class studentController {

    //    private final StudentRepository studentRepository;
    private final StudentService studentService;

    public studentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // get all students

    @GetMapping("/students")
    private ResponseEntity<List<Studentdto> > getStudent() {
        System.out.println("tomcat server running on port" + 4040);
//        return ResponseEntity.ok(studentService.getAllStudents());
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }


    // get student on the basis of his/her id
    @GetMapping("/students/{id}")

    public ResponseEntity<Studentdto> getStudentById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // creating new Student
    @PostMapping("/AddStudent")
    public ResponseEntity<Studentdto>AddStudent(@RequestBody @Valid AddStudentDto addStudentDto){

        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.AddStudent(addStudentDto));

    }

    // delete student by it's id
   @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> DeleteStudentById(@PathVariable Long id){
        studentService.DeleteStudentById(id);
        return ResponseEntity.noContent().build();
   }

    // update student
    @PutMapping("/students/{id}")
    public ResponseEntity<Studentdto>UpdateStudent(@PathVariable Long id,@RequestBody AddStudentDto addStudentDto){

        return ResponseEntity.status(HttpStatus.OK).body(studentService.UpdateStudent(id,addStudentDto));
    }

    @PatchMapping("/students/{id}")
    public ResponseEntity<Studentdto>PartialUpdateStudent(@PathVariable Long id, @RequestBody Map<String,Object> update){

        return ResponseEntity.status(HttpStatus.OK).body(studentService.UpdateStudentPartial(id,update));
    }



}
