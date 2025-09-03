package com.Pratyagra.User_Service.Utilities;

import com.Pratyagra.User_Service.DTO.UserDTO;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SanityUtils {

    private final PasswordEncoder encoder;

    public SanityUtils(PasswordEncoder encoder){
        this.encoder = encoder;
    }
    public void sanitize(UserDTO uDTO){
        //sanitize and encode password
        if(uDTO.getPassword().isEmpty()||uDTO.getPassword().isBlank()){
            uDTO.setPassword(encoder.encode(""));
        }else{
            uDTO.setPassword(encoder.encode(uDTO.getPassword()));
        }

        //sanitize email id
        if(uDTO.getEmailId().isBlank()||uDTO.getEmailId().isEmpty()){
            uDTO.setEmailId("");
        }

        //sanitize phone number
        if(uDTO.getPhoneNumber().isEmpty()||uDTO.getPhoneNumber().isBlank()){
            uDTO.setPhoneNumber("");
        }
        //sanitize user name
        if(uDTO.getUserName().isEmpty()||uDTO.getUserName().isBlank()){
            uDTO.setUserName("default_user");
        }
    }

    public Long sanitizeString(String string){
        if(string.isBlank()||string.isEmpty()){
            return 0L;
        }
        return Long.valueOf(string);
    }
}
