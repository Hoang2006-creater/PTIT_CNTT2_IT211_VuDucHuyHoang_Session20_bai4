package com.re.session20_bai4.respository;

import com.re.session20_bai4.entity.Enrollment;
import com.re.session20_bai4.entity.Student;
import com.re.session20_bai4.entity.StudentToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {

    Optional<Student> findByEmail(String email);
}

