package org.example.mtom.DTO.IN;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTOIN {
    @NotEmpty
    @Size(min = 2, max = 20)
    private String name;
    @Email
    @NotEmpty
    private String email;
    @NotNull
    @Digits(integer = 10, fraction = 2)
    @DecimalMin("0.0")
    private BigDecimal salary;
    @NotNull
    @Min(value = 18, message = "Teacher should be older than 18")
    private Integer age;
}
