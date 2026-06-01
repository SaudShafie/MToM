package org.example.mtom.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.mtom.Api.ApiResponse;
import org.example.mtom.DTO.IN.TeacherDTOIN;
import org.example.mtom.Model.Teacher;
import org.example.mtom.Service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@AllArgsConstructor
public class TeacherController {
    private TeacherService teacherService;

    @GetMapping("/get")
    public ResponseEntity<?> get() {
        return ResponseEntity.ok(teacherService.findAll());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getTeacherById(@PathVariable Integer id) {
        return ResponseEntity.ok(teacherService.findById(id));
    }

    @GetMapping("/details/{id}")
    public ResponseEntity<?> getTeacherDetails(@PathVariable Integer id) {
        return ResponseEntity.ok(teacherService.getTeacherDetails(id));
    }

    @PostMapping("/add")
    public ResponseEntity<?> saveTeacher(@RequestBody @Valid TeacherDTOIN teacherDTOIN) {
        teacherService.save(teacherDTOIN);
        return ResponseEntity.ok().body(new ApiResponse("Teacher has been saved successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable Integer id, @RequestBody @Valid Teacher teacher) {
        teacherService.Update(id, teacher);
        return ResponseEntity.ok().body(new ApiResponse("Teacher has been updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer id) {
        teacherService.delete(id);
        return ResponseEntity.ok().body(new ApiResponse("Teacher has been deleted successfully"));
    }
}
