package org.example.mtom.Service;

import org.example.mtom.Api.ApiException;
import org.example.mtom.DTO.IN.AddressDTOIN;
import org.example.mtom.DTO.OUT.AddressDTOOUT;
import org.example.mtom.Model.Address;
import org.example.mtom.Model.Teacher;
import org.example.mtom.Repository.AddressRepository;
import org.example.mtom.Repository.TeacherRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class AddressService {
    private AddressRepository addressRepository;
    private TeacherRepository teacherRepository;

    public List<AddressDTOOUT> get() {
        List<Address> addresses = addressRepository.findAll();
        List<AddressDTOOUT> addressDTOOUT = new ArrayList<>();
        for (Address address : addresses) {
            addressDTOOUT.add(convertAddressToAddressDTOOUT(address));
        }
        return addressDTOOUT;
    }

    public void create(AddressDTOIN addressDTOIN) {
        Teacher teacher = teacherRepository.findTeacherById(addressDTOIN.getTeacher_id());
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        Address address = new Address();
        address.setStreet(addressDTOIN.getStreet());
        address.setArea(addressDTOIN.getArea());
        address.setBuildingNumber(addressDTOIN.getBuildingNumber());
        address.setTeacher(teacher);
        addressRepository.save(address);
    }

    public void update(AddressDTOIN addressDTOIN) {
        Address address = addressRepository.findAddressById(addressDTOIN.getTeacher_id());
        if (address == null) {
            throw new ApiException("Teacher not found");
        }
        address.setStreet(addressDTOIN.getStreet());
        address.setArea(addressDTOIN.getArea());
        address.setBuildingNumber(addressDTOIN.getBuildingNumber());
        addressRepository.save(address);
    }

    public void delete(Integer teacherId) {
        Address address = addressRepository.findAddressById(teacherId);
        if (address == null) {
            throw new ApiException("Teacher not found");
        }
        addressRepository.delete(address);
    }

    public AddressDTOOUT convertAddressToAddressDTOOUT(Address address) {
        if (address == null) {
            return null;
        }
        return new AddressDTOOUT(address.getStreet(), address.getArea(), address.getBuildingNumber());
    }
}
