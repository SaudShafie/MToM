package org.example.mtom.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.mtom.Api.ApiResponse;
import org.example.mtom.DTO.IN.ChangeMajorDTOIN;
import org.example.mtom.DTO.IN.StudentDTOIN;
import org.example.mtom.Model.Student;
import org.example.mtom.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@AllArgsConstructor
public class StudentController {
    private StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> get() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Integer id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<?> saveStudent(@RequestBody @Valid StudentDTOIN studentDTOIN) {
        studentService.save(studentDTOIN);
        return ResponseEntity.ok().body(new ApiResponse("Student has been saved successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer id, @RequestBody @Valid Student student) {
        studentService.Update(id, student);
        return ResponseEntity.ok().body(new ApiResponse("Student has been updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id) {
        studentService.delete(id);
        return ResponseEntity.ok().body(new ApiResponse("Student has been deleted successfully"));
    }

    @PutMapping("/change-major/{id}")
    public ResponseEntity<?> changeMajor(@PathVariable Integer id, @RequestBody @Valid ChangeMajorDTOIN changeMajorDTOIN) {
        studentService.changeMajor(id, changeMajorDTOIN);
        return ResponseEntity.ok().body(new ApiResponse("Student major changed and courses dropped successfully"));
    }
}
