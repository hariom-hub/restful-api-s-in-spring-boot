package com.REST.service;
import com.REST.dto.AddStudentDto;
import com.REST.dto.Studentdto;

import java.util.*;
public interface StudentService {

    List<Studentdto>getAllStudents();
    Studentdto getStudentById(Long id);
    Studentdto AddStudent(AddStudentDto addStudentDto);
    void DeleteStudentById(Long id);

    Studentdto UpdateStudent(Long id, AddStudentDto addStudentDto);
    Studentdto UpdateStudentPartial(Long id, Map<String,Object>update);
}
