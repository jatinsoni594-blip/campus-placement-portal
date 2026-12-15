
package com.example.campus;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {
                boolean existsByEmail(String email);
}
