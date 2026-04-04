package com.REST.service.impl;

import com.REST.dto.AddStudentDto;
import com.REST.dto.Studentdto;
import com.REST.entity.Student;
import com.REST.repository.StudentRepository;
import com.REST.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<Studentdto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<Studentdto> studentdto = students.stream().map(Student -> new Studentdto(Student.getId(), Student.getName(), Student.getEmail(), Student.getAge(), Student.getEducation())).toList();

        return studentdto;
    }

    @Override

    public Studentdto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found"));
        return modelMapper.map(student, Studentdto.class);
    }

    @Override
    public Studentdto AddStudent(AddStudentDto addStudentDto) {

        Student newStudent = modelMapper.map(addStudentDto, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, Studentdto.class);
    }

    @Override
    public void DeleteStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student does not exists with id = " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public Studentdto UpdateStudent(Long id, AddStudentDto addStudentDto) {

        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("no student exists with id = " + id));
        modelMapper.map(addStudentDto, student);
        student = studentRepository.save(student);
        return modelMapper.map(student, Studentdto.class);
    }

    @Override
    public Studentdto UpdateStudentPartial(Long id, Map<String, Object> update) {


        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("no student found with id = " + id));
        // lambda function
        update.forEach((field, value) -> {
            switch (field) {
                case "email":
                    student.setEmail((String) value);
                    break;
                case "name":
                    student.setName((String) value);
                    break;
                case "age":
                    student.setAge((int) value);
                    break;
                case "education":
                    student.setEducation((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported.");
            }
        });
        Student updatedStudent = studentRepository.save(student);
        return modelMapper.map(updatedStudent, Studentdto.class);


    }


}
