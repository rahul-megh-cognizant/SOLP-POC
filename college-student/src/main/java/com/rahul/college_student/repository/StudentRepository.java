package com.rahul.college_student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rahul.college_student.models.Student;
import com.rahul.college_student.models.enums.StudentStatus;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT s FROM Student s WHERE s.status = :status")
    public List<Student> findAllByStatus(@Param("status") StudentStatus status);
}
