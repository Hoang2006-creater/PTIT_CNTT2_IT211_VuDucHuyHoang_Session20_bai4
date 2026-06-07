package com.re.session20_bai4.respository;

import com.re.session20_bai4.entity.Student;
import com.re.session20_bai4.entity.StudentToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentTokenRepository
        extends JpaRepository<StudentToken,Long> {

    Optional<StudentToken> findByTokenString(String token);

    List<StudentToken> findByStudent(Student student);
}
