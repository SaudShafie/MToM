package org.example.mtom.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTOOUT {
    private String street;
    private String area;
    private Integer buildingNumber;
}
