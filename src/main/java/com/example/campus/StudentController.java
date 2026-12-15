package com.example.campus;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping
public Student registerStudent(@Valid @RequestBody Student student) {

    if (studentRepository.existsByEmail(student.getEmail())) {
        throw new ResponseStatusException(
            HttpStatus.CONFLICT,
            "Email is already registered"
        );
    }

    return studentRepository.save(student);
}

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

@GetMapping("/{id}")
public Student getStudentById(@PathVariable Long id) {

    return studentRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Student not found"
        ));
}

@PutMapping("/{id}")
public Student updateStudent(
        @PathVariable Long id,
        @Valid @RequestBody Student updatedStudent) {

    Student existingStudent = studentRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Student not found"
        ));

    if (!existingStudent.getEmail().equals(updatedStudent.getEmail())
            && studentRepository.existsByEmail(updatedStudent.getEmail())) {
        throw new ResponseStatusException(
            HttpStatus.CONFLICT,
            "Email is already registered"
        );
    }

    existingStudent.setName(updatedStudent.getName());
    existingStudent.setEmail(updatedStudent.getEmail());
    existingStudent.setCourse(updatedStudent.getCourse());

    return studentRepository.save(existingStudent);
}


@DeleteMapping("/{id}")
public String deleteStudent(@PathVariable Long id) {

    Student student = studentRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Student not found"
        ));

    studentRepository.delete(student);

    return "Student deleted successfully";
}

}
