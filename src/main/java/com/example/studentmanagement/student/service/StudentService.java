package com.example.studentmanagement.student.service;

import com.example.studentmanagement.student.dto.AddStudentRequestDto;
import com.example.studentmanagement.student.dto.StudentDto;
import com.example.studentmanagement.student.entity.student;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface StudentService {


    List<StudentDto> getAllStudents();



        StudentDto getStudentbyId(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(long id);

     StudentDto updateById(Long id, AddStudentRequestDto addStudentRequestDto);
}
