package com.REST.service.impl;

import com.REST.dto.Studentdto;
import com.REST.entity.Student;
import com.REST.repository.StudentRepository;
import com.REST.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import java.util.List;
import java.util.function.Supplier;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<Studentdto> getAllStudents(){
        List<Student>students = studentRepository.findAll();
        List<Studentdto>studentdto = students.stream().map(Student->new Studentdto(Student.getId(),Student.getName(),Student.getEmail(),Student.getAge(),Student.getEducation())).toList();

        return studentdto;
    }

    @Override

    public Studentdto getStudentById(long id){
        Student student =  studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found"));
        return modelMapper.map(student,Studentdto.class);
    }
}
