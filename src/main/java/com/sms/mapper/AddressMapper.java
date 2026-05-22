package com.sms.mapper;

import com.sms.dto.AddressDto;
import com.sms.entity.Address;

public class AddressMapper {
    public static AddressDto convertEntityToDto(Address address) {
        AddressDto dto = new AddressDto();
        dto.setId(address.getId());
        dto.setAddressLine1(address.getAddressLine1());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setPinCode(address.getPinCode());
        dto.setType(address.getType());
        return dto;
    }
    public static Address convertDtoToEntity(AddressDto addressDto) {
        Address address = new Address();
        address.setId(addressDto.getId());
        address.setAddressLine1(addressDto.getAddressLine1());
        address.setCity(addressDto.getCity());
        address.setState(addressDto.getState());
        address.setPinCode(addressDto.getPinCode());
        address.setType(addressDto.getType());
        return address;
    }
}
