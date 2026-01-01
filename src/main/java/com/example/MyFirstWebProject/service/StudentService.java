package com.example.MyFirstWebProject.service;

import com.example.MyFirstWebProject.dto.AddStudentRequestDto;
import com.example.MyFirstWebProject.dto.StudentDto;

import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById( Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);


    void deleteStudentById(Long id);
}
