package com.REST.service;
import com.REST.dto.Studentdto;

import java.util.*;
public interface StudentService {

    List<Studentdto>getAllStudents();
    Studentdto getStudentById(long id);
}
