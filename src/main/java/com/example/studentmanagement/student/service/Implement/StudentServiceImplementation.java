package com.example.studentmanagement.student.service.Implement;

import com.example.studentmanagement.student.dto.AddStudentRequestDto;
import com.example.studentmanagement.student.dto.StudentDto;
import com.example.studentmanagement.student.entity.student;
import com.example.studentmanagement.student.repository.StudentRepository;
import com.example.studentmanagement.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImplementation implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudents() {
        List<student> students= studentRepository.findAll();
        List<StudentDto> studentDtoList = students.stream()
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getName(),
                        student.getEmail())).toList();


        return studentDtoList;
    }

    @Override
    public StudentDto getStudentbyId(Long id) {
        student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        return  modelMapper.map(student,StudentDto.class);

    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
       student student= modelMapper.map(addStudentRequestDto, com.example.studentmanagement.student.entity.student.class);
       student student1= studentRepository.save(student);

        return modelMapper.map(student1,StudentDto.class);
    }

    @Override
    public void deleteStudentById(long id) {
        if(! studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exists by ID"+id);
        }
        else{
            studentRepository.deleteById(id);

        }
    }

    @Override
    public StudentDto updateById(Long id, AddStudentRequestDto addStudentRequestDto) {
        student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        modelMapper.map(addStudentRequestDto,student);
        student= studentRepository.save(student);
        return  modelMapper.map(student,StudentDto.class);
    }
}
