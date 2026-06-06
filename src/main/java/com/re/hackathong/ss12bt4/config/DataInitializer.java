package com.re.hackathong.ss12bt4.config;

import com.re.hackathong.ss12bt4.model.Student;
import com.re.hackathong.ss12bt4.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final StudentRepository studentRepository;

    @Override
    public void run(String... args) throws Exception {
        Student student1 = new Student(null, "SV001", "Nguyễn Văn A", "Công Nghệ Thông Tin", 3.5);
        Student student2 = new Student(null, "SV002", "Trần Thị B", "Kinh Tế", 3.8);
        Student student3 = new Student(null, "SV003", "Phạm Hữu C", "Kỹ Thuật", 3.2);

        studentRepository.save(student1);
        studentRepository.save(student2);
        studentRepository.save(student3);

        System.out.println("========================================");
        System.out.println("Sample data has been initialized!");
        System.out.println("========================================");
    }
}

