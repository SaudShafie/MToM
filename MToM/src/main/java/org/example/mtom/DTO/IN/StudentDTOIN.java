package org.example.mtom.DTO.IN;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentDTOIN {
    @NotEmpty
    @Size(min = 2, max = 100)
    private String name;
    @NotEmpty
    @Size(min = 2, max = 100)
    private String major;
}
