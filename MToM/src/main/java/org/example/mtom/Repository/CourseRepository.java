package org.example.mtom.Repository;

import org.example.mtom.Model.Course;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {
    @EntityGraph(attributePaths = {"teacher", "students"})
    Course findCourseById(Integer id);

    @EntityGraph(attributePaths = {"teacher", "students"})
    @Override
    List<Course> findAll();
}
