package org.example.mtom.Service;

import org.example.mtom.Api.ApiException;
import org.example.mtom.DTO.IN.TeacherDTOIN;
import org.example.mtom.DTO.OUT.CourseDTOOUT;
import org.example.mtom.DTO.OUT.TeacherDTOOUT;
import org.example.mtom.Model.Course;
import org.example.mtom.Model.Teacher;
import org.example.mtom.Repository.TeacherRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class TeacherService {
    private TeacherRepository teacherRepository;
    private AddressService addressService;

    @Transactional(readOnly = true)
    public List<TeacherDTOOUT> findAll() {
        List<Teacher> teachers = teacherRepository.findAll();
        List<TeacherDTOOUT> teacherDTOS = new ArrayList<>();
        for (Teacher teacher : teachers) {
            teacherDTOS.add(convertTeacherToTeacherDTOOUT(teacher));
        }
        return teacherDTOS;
    }

    public void save(TeacherDTOIN teacher) {
        Teacher teacher1 = new Teacher();
        teacher1.setName(teacher.getName());
        teacher1.setEmail(teacher.getEmail());
        teacher1.setSalary(teacher.getSalary());
        teacher1.setAge(teacher.getAge());
        teacherRepository.save(teacher1);
    }

    public void delete(Integer id) {
        Teacher teacher = findById(id);
        teacherRepository.delete(teacher);
    }

    public void Update(Integer id, Teacher teacher) {
        Teacher teacher1 = findById(id);
        if (teacher1 == null) {
            throw new ApiException("no teacher found");
        }
        teacher1.setName(teacher.getName());
        teacher1.setEmail(teacher.getEmail());
        teacher1.setSalary(teacher.getSalary());
        teacher1.setAge(teacher.getAge());
        teacherRepository.save(teacher1);
    }

    @Transactional(readOnly = true)
    public Teacher findById(Integer id) {
        return teacherRepository.findTeacherById(id);
    }

    @Transactional(readOnly = true)
    public TeacherDTOOUT getTeacherDetails(Integer id) {
        Teacher teacher = findById(id);
        if (teacher == null) {
            throw new ApiException("no teacher found");
        }
        return convertTeacherToTeacherDTOOUT(teacher);
    }

    public TeacherDTOOUT convertTeacherToTeacherDTOOUT(Teacher teacher) {
        if (teacher == null) {
            throw new ApiException("no teacher found");
        }
        Set<CourseDTOOUT> courseDTOOUTS = new HashSet<>();
        if (teacher.getCourses() != null) {
            for (Course course : teacher.getCourses()) {
                courseDTOOUTS.add(new CourseDTOOUT(course.getId(), course.getName()));
            }
        }
        return new TeacherDTOOUT(
                teacher.getId(),
                teacher.getName(),
                teacher.getEmail(),
                teacher.getAge(),
                addressService.convertAddressToAddressDTOOUT(teacher.getAddress()),
                courseDTOOUTS
        );
    }
}
