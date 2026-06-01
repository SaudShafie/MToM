package org.example.mtom.Service;

import org.example.mtom.Api.ApiException;
import org.example.mtom.DTO.IN.CourseDTOIN;
import org.example.mtom.DTO.OUT.CourseDTOOUT;
import org.example.mtom.DTO.OUT.CourseTeacherDTOOUT;
import org.example.mtom.DTO.OUT.StudentDTOOUT;
import org.example.mtom.Model.Course;
import org.example.mtom.Model.Student;
import org.example.mtom.Model.Teacher;
import org.example.mtom.Repository.CourseRepository;
import org.example.mtom.Repository.StudentRepository;
import org.example.mtom.Repository.TeacherRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class CourseService {
    private CourseRepository courseRepository;
    private TeacherRepository teacherRepository;
    private StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<CourseDTOOUT> findAll() {
        List<Course> courses = courseRepository.findAll();
        List<CourseDTOOUT> courseDTOS = new ArrayList<>();
        for (Course course : courses) {
            courseDTOS.add(convertCourseToCourseDTOOUT(course));
        }
        return courseDTOS;
    }

    public void create(Integer teacherId, CourseDTOIN courseDTOIN) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if (teacher == null) {
            throw new ApiException("no teacher found");
        }
        Course course1 = new Course();
        course1.setName(courseDTOIN.getName());
        course1.setTeacher(teacher);
        courseRepository.save(course1);
    }

    public void delete(Integer id) {
        Course course = findById(id);
        if (course == null) {
            throw new ApiException("no course found");
        }
        courseRepository.delete(course);
    }

    public void Update(Integer id, Course course) {
        Course course1 = findById(id);
        if (course1 == null) {
            throw new ApiException("no course found");
        }
        course1.setName(course.getName());
        courseRepository.save(course1);
    }

    @Transactional(readOnly = true)
    public Course findById(Integer id) {
        return courseRepository.findCourseById(id);
    }

    @Transactional(readOnly = true)
    public CourseTeacherDTOOUT getTeacherNameByCourseId(Integer courseId) {
        Course course = findById(courseId);
        if (course == null) {
            throw new ApiException("no course found");
        }
        if (course.getTeacher() == null) {
            throw new ApiException("no teacher found for this course");
        }
        return new CourseTeacherDTOOUT(course.getTeacher().getName());
    }

    @Transactional(readOnly = true)
    public List<StudentDTOOUT> getStudentsByCourseId(Integer courseId) {
        Course course = findById(courseId);
        if (course == null) {
            throw new ApiException("no course found");
        }
        List<StudentDTOOUT> students = new ArrayList<>();
        if (course.getStudents() != null) {
            for (Student student : course.getStudents()) {
                students.add(new StudentDTOOUT(student.getId(), student.getName(), student.getMajor()));
            }
        }
        return students;
    }

    public void enrollStudent(Integer courseId, Integer studentId) {
        Course course = findById(courseId);
        Student student = studentRepository.findStudentById(studentId);
        if (course == null) {
            throw new ApiException("no course found");
        }
        if (student == null) {
            throw new ApiException("no student found");
        }
        course.getStudents().add(student);
        student.getCourses().add(course);
        courseRepository.save(course);
        studentRepository.save(student);
    }

    public CourseDTOOUT convertCourseToCourseDTOOUT(Course course) {
        return new CourseDTOOUT(course.getId(), course.getName());
    }
}
