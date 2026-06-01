package org.example.mtom.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.mtom.Api.ApiResponse;
import org.example.mtom.DTO.IN.CourseDTOIN;
import org.example.mtom.Model.Course;
import org.example.mtom.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@AllArgsConstructor
public class CourseController {
    private CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> get() {
        return ResponseEntity.ok(courseService.findAll());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Integer id) {
        return ResponseEntity.ok(courseService.findById(id));
    }

    @GetMapping("/teacher/{id}")
    public ResponseEntity<?> getTeacherNameByCourseId(@PathVariable Integer id) {
        return ResponseEntity.ok(courseService.getTeacherNameByCourseId(id));
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<?> getStudentsByCourseId(@PathVariable Integer id) {
        return ResponseEntity.ok(courseService.getStudentsByCourseId(id));
    }

    @PostMapping("/add/{id}")
    public ResponseEntity<?> addCourse(@PathVariable Integer id, @RequestBody @Valid CourseDTOIN courseDTOIN) {
        courseService.create(id, courseDTOIN);
        return ResponseEntity.ok().body(new ApiResponse("Course created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id, @RequestBody @Valid Course course) {
        courseService.Update(id, course);
        return ResponseEntity.ok().body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id) {
        courseService.delete(id);
        return ResponseEntity.ok().body(new ApiResponse("Course deleted successfully"));
    }

    @PutMapping("/enroll/{course_id}/{student_id}")
    public ResponseEntity<?> enrollStudent(@PathVariable Integer course_id, @PathVariable Integer student_id) {
        courseService.enrollStudent(course_id, student_id);
        return ResponseEntity.ok().body(new ApiResponse("Student enrolled successfully"));
    }
}
