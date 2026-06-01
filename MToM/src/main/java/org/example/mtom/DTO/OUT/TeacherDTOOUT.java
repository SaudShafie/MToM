package org.example.mtom.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTOOUT {
    private Integer id;
    private String name;
    private String email;
    private Integer age;
    private AddressDTOOUT addressDTOOUT;
    private Set<CourseDTOOUT> courses;
}
