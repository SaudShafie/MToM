package org.example.mtom.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.mtom.Api.ApiResponse;
import org.example.mtom.DTO.IN.AddressDTOIN;
import org.example.mtom.Service.AddressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher-address")
@AllArgsConstructor
public class TeacherAddressController {
    private AddressService addressService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTeacherAddresses() {
        return ResponseEntity.ok(addressService.get());
    }

    @PostMapping("/add/{id}")
    public ResponseEntity<?> createTeacherAddress(@PathVariable Integer id, @RequestBody @Valid AddressDTOIN addressDTOIN) {
        addressService.create(addressDTOIN);
        return ResponseEntity.ok().body(new ApiResponse("Teacher address created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacherAddress(@PathVariable Integer id, @RequestBody @Valid AddressDTOIN addressDTOIN) {
        addressService.update(addressDTOIN);
        return ResponseEntity.ok().body(new ApiResponse("Teacher address updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacherAddress(@PathVariable Integer id) {
        addressService.delete(id);
        return ResponseEntity.ok().body(new ApiResponse("Teacher address deleted successfully"));
    }
}
