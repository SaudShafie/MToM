package org.example.mtom.DTO.IN;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTOIN {
    @NotEmpty
    @Size(min = 2, max = 100)
    private String street;
    @NotEmpty
    @Size(min = 2, max = 100)
    private String area;
    @NotNull
    @Min(1)
    private Integer buildingNumber;
    private Integer teacher_id;
}
