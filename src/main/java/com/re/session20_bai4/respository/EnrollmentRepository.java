package com.re.session20_bai4.respository;

import com.re.session20_bai4.entity.Enrollment;
import com.re.session20_bai4.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment,Long> {

    List<Enrollment> findByStudent(Student student);
}
