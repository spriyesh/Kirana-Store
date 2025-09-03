package com.Pratyagra.User_Service.Utilities;

import com.Pratyagra.User_Service.DTO.AddressDTO;
import com.Pratyagra.User_Service.DTO.UserDTO;
import com.Pratyagra.User_Service.Entities.Address;
import com.Pratyagra.User_Service.Entities.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MappingUtils {
    public User mapUserDTOToUser(UserDTO userDTO){
        List<AddressDTO>addressDTOList = userDTO.getAddressList();
        List<Address>addressList  = new ArrayList<>();
        for(AddressDTO aDTO:addressDTOList){
            addressList.add(mapAddressDTOToAddress(aDTO));
        }
        User u = null;
        if(userDTO.getUserId()==null) {
            u = new User.UserBuilder().username(userDTO.getUserName())
                    .emailId(userDTO.getEmailId()).password(userDTO.getPassword())
                    .phoneNumber(userDTO.getPhoneNumber()).address(addressList).build();
        }else{
            u = new User.UserBuilder().userId(userDTO.getUserId()).address(addressList)
                    .username(userDTO.getUserName()).emailId(userDTO.getEmailId()).password(userDTO.getPassword())
                    .phoneNumber(userDTO.getPhoneNumber()).build();
        }
        return u;
    }

    public UserDTO mapUserToUserDTO(User user){
        List<Address> addressList = user.getAddressList();
        List<AddressDTO>addressDTOList = new ArrayList<>();
        for(Address address:addressList){
            addressDTOList.add(mapAddressToAddressDTO(address));
        }
        return new UserDTO.UserDTOBuilder().username(user.getUserName())
                .emailId(user.getEmailId()).password(user.getPassword())
                .phoneNumber(user.getPhoneNumber()).address(addressDTOList).userID(user.getUserId()).build();
    }

    public AddressDTO mapAddressToAddressDTO(Address address){
        return new AddressDTO.AddressBuilder().country(address.getCountry())
                .houseName(address.getHouseName()).streetName(address.getStreetName())
                .pinCode(address.getPinCode()).state(address.getState()).district(address.getDistrict())
                .build();
    }

    public Address mapAddressDTOToAddress(AddressDTO addressDTO){
        return new Address.AddressBuilder().country(addressDTO.getCountry())
                .state(addressDTO.getState()).district(addressDTO.getDistrict())
                .houseName(addressDTO.getHouseName()).streetName(addressDTO.getStreetName())
                .pinCode(addressDTO.getPinCode()).build();
    }

}
