package com.re.hackathong.ss12bt4.repository;

import com.re.hackathong.ss12bt4.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}

