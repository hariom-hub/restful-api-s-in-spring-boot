package com.REST.controller;

import com.REST.dto.Studentdto;
import com.REST.entity.Student;
import com.REST.repository.StudentRepository;
import com.REST.service.StudentService;
import com.REST.service.impl.StudentServiceImpl;
import freemarker.ext.beans.TemplateAccessible;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.ui.Model;

import javax.swing.text.html.HTML;
import java.util.List;

@RestController
@Controller
//@AllArgsConstructor

public class studentController {

    //    private final StudentRepository studentRepository;
    private final StudentService studentService;

    public studentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // get all students

    @GetMapping("/students")
    private List<Studentdto> getStudent() {
        System.out.println("tomcat server running on port" + 4040);
        return studentService.getAllStudents();
    }


    // get student on the basis of his/her id
    @GetMapping("/students/{id}")

    public Studentdto getStudentById(@PathVariable long id){
        return studentService.getStudentById(id);
    }


}
