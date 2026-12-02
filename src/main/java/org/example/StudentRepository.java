package org.example;

import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface StudentRepository
extends JpaRepository<Student, Integer>{


    Optional<Student> findByNameIgnoreCase(String name);
   void deleteByNameIgnoreCase(String name);
}
