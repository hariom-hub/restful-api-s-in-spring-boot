package com.REST.service;
import com.REST.dto.AddStudentDto;
import com.REST.dto.Studentdto;

import java.util.*;
public interface StudentService {

    

    List<Studentdto>getAllStudents(); // returns the list of students present in the sql db
    Studentdto getStudentById(Long id); // returns a student on the basis of his/her id
    Studentdto AddStudent(AddStudentDto addStudentDto); // takes whole student (student dto) and adds it to sql db and returns ok status
    void DeleteStudentById(Long id); // takes id of student to delete it's record and returns null

    Studentdto UpdateStudent(Long id, AddStudentDto addStudentDto); // takes id of student and updates record into db (totally) 
    Studentdto UpdateStudentPartial(Long id, Map<String,Object>update); // takes id of student and partially updates it's record.
}
