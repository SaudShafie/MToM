package org.example.mtom.Service;

import org.example.mtom.Api.ApiException;
import org.example.mtom.DTO.IN.ChangeMajorDTOIN;
import org.example.mtom.DTO.IN.StudentDTOIN;
import org.example.mtom.DTO.OUT.StudentDTOOUT;
import org.example.mtom.Model.Course;
import org.example.mtom.Model.Student;
import org.example.mtom.Repository.CourseRepository;
import org.example.mtom.Repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
@AllArgsConstructor
public class StudentService {
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    @Transactional(readOnly = true)
    public List<StudentDTOOUT> findAll() {
        List<Student> students = studentRepository.findAll();
        List<StudentDTOOUT> studentDTOS = new ArrayList<>();
        for (Student student : students) {
            studentDTOS.add(convertStudentToStudentDTOOUT(student));
        }
        return studentDTOS;
    }

    public void save(StudentDTOIN studentDTOIN) {
        Student student1 = new Student();
        student1.setName(studentDTOIN.getName());
        student1.setMajor(studentDTOIN.getMajor());
        studentRepository.save(student1);
    }

    public void delete(Integer id) {
        Student student = findById(id);
        if (student == null) {
            throw new ApiException("no student found");
        }
        clearStudentCourses(student);
        studentRepository.delete(student);
    }

    public void Update(Integer id, Student student) {
        Student student1 = findById(id);
        if (student1 == null) {
            throw new ApiException("no student found");
        }
        student1.setName(student.getName());
        student1.setMajor(student.getMajor());
        studentRepository.save(student1);
    }

    @Transactional
    public void changeMajor(Integer studentId, ChangeMajorDTOIN changeMajorDTOIN) {
        Student student = findById(studentId);
        if (student == null) {
            throw new ApiException("no student found");
        }
        clearStudentCourses(student);
        student.setMajor(changeMajorDTOIN.getMajor());
        studentRepository.save(student);
    }

    @Transactional(readOnly = true)
    public Student findById(Integer id) {
        return studentRepository.findStudentById(id);
    }

    public StudentDTOOUT convertStudentToStudentDTOOUT(Student student) {
        return new StudentDTOOUT(student.getId(), student.getName(), student.getMajor());
    }

    private void clearStudentCourses(Student student) {
        for (Course course : new HashSet<>(student.getCourses())) {
            course.getStudents().remove(student);
            courseRepository.save(course);
        }
        student.getCourses().clear();
    }
}
