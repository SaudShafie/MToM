package org.example.mtom.Repository;

import org.example.mtom.Model.Teacher;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher,Integer> {
    @EntityGraph(attributePaths = {"courses", "address"})
    Teacher findTeacherById(Integer id);

    @EntityGraph(attributePaths = {"courses", "address"})
    @Override
    List<Teacher> findAll();
}
