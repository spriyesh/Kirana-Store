package com.Pratyagra.User_Service.Services;

import com.Pratyagra.User_Service.DTO.UserDTO;
import com.Pratyagra.User_Service.Entities.User;
import com.Pratyagra.User_Service.Repositories.UserRepository;
import com.Pratyagra.User_Service.Utilities.SanityUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Pratyagra.User_Service.Utilities.*;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final MappingUtils mappingUtil;
    private final SanityUtils sanityUtil;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserRepository repository,MappingUtils mappingUtil,SanityUtils sanityUtil,PasswordEncoder passwordEncoder){
        this.userRepository = repository;
        this.mappingUtil = mappingUtil;
        this.sanityUtil = sanityUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<UserDTO> registerUser(UserDTO uDTO){
        if(uDTO==null){
            return Optional.empty();
        }
        sanityUtil.sanitize(uDTO);
        User user = mappingUtil.mapUserDTOToUser(uDTO);
        Optional<User>optUser = userRepository.save(user);
        if(optUser.isPresent()){
            return Optional.of(mappingUtil.mapUserToUserDTO(optUser.get()));
        }
        return Optional.empty();
    }

    public Optional<UserDTO> loginUser(String userName,String password){
        if(userName.isEmpty()||userName.isBlank()){
            return Optional.empty();
        }
        if(password.isEmpty()||password.isBlank()){
            return Optional.empty();
        }
        boolean isMatch = true;
        Optional<User>userOpt = userRepository.findByUserName(userName);
        if(userOpt.isPresent()){
             isMatch = passwordEncoder.matches(password,userOpt.get().getPassword());
             if(isMatch){
                 UserDTO userDTO = mappingUtil.mapUserToUserDTO(userOpt.get());
                 return Optional.of(userDTO);
             }
        }
        return Optional.empty();
    }

    public boolean deleteUser(String userName){
        if(userName.isEmpty()||userName.isBlank()){
            return false;
        }
        try{
            userRepository.deleteByUserName(userName);
            return true;
        }catch(Exception e){
            System.out.println("Exception occurred while deleting user.");
        }
        return false;
    }

    public Optional<UserDTO> updateUser(UserDTO userDTO){
        if(userDTO==null){
            return Optional.empty();
        }
        sanityUtil.sanitize(userDTO);
        User user = mappingUtil.mapUserDTOToUser(userDTO);
        try{
            Optional<User> uOpt = userRepository.save(user);
            if(uOpt.isPresent()) {
                return Optional.of(mappingUtil.mapUserToUserDTO(uOpt.get()));
            }else{
                return Optional.empty();
            }
        }catch(Exception e){
            System.out.println("Error occurred while updating user.");
        }
        return Optional.empty();
    }
}
