package com.re.hackathong.ss12bt4.service;

import com.re.hackathong.ss12bt4.exception.StudentNotFoundException;
import com.re.hackathong.ss12bt4.model.Student;
import com.re.hackathong.ss12bt4.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);
    private final StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        logger.info("Fetching all students");
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        logger.info("Fetching student with ID: {}", id);
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student createStudent(Student student) {
        logger.info("Creating student: {}", student.getStudentCode());
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        logger.info("Updating student with ID: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        student.setStudentCode(studentDetails.getStudentCode());
        student.setFullName(studentDetails.getFullName());
        student.setMajor(studentDetails.getMajor());
        student.setGpa(studentDetails.getGpa());

        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        logger.info("Deleting student with ID: {}", id);
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }
}

