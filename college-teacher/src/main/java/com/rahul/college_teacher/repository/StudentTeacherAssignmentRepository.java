package com.rahul.college_teacher.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rahul.college_teacher.models.StudentTeacherAssignment;

@Repository
public interface StudentTeacherAssignmentRepository extends JpaRepository<StudentTeacherAssignment, Long> {

    boolean existsByStudentId(Long studentId);

    Optional<StudentTeacherAssignment> findByStudentId(Long studentId);

    @Query("Select sta.studentId from StudentTeacherAssignment sta where sta.teacher.id = :teacherId")
    List<Long> findStudentIdsByTeacherId(@Param("teacherId") Long teacherId);
}
