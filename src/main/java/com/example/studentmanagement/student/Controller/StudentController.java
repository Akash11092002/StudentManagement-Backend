package com.example.studentmanagement.student.Controller;

import com.example.studentmanagement.student.dto.AddStudentRequestDto;
import com.example.studentmanagement.student.dto.StudentDto;
import com.example.studentmanagement.student.entity.student;
import com.example.studentmanagement.student.repository.StudentRepository;
import com.example.studentmanagement.student.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;




    @GetMapping("/Student")
    public ResponseEntity<List<StudentDto>> getstudent (){
        return  ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/Students/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return  ResponseEntity.ok( studentService.getStudentbyId(id));
    }

    @PostMapping("/students")
    public  ResponseEntity <StudentDto >createnewStudent( @RequestBody  @Valid AddStudentRequestDto addStudentRequestDto){

        return  ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));

    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteAsStudent(@PathVariable long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();

    }

    @PutMapping("/Students/{id}")
    public ResponseEntity<StudentDto> updateStudentById( @PathVariable Long id ,@RequestBody  @Valid AddStudentRequestDto addStudentRequestDto){

        return ResponseEntity.ok(
                studentService.updateById(id, addStudentRequestDto));
    }



}
