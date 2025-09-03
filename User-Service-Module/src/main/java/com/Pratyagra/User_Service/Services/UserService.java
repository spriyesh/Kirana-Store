package com.Pratyagra.User_Service.Services;

import com.Pratyagra.User_Service.DTO.UserDTO;
import com.Pratyagra.User_Service.Entities.User;
import com.Pratyagra.User_Service.Repositories.UserRepository;
import com.Pratyagra.User_Service.Utilities.SanityUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Pratyagra.User_Service.Utilities.*;
import org.springframework.transaction.annotation.Transactional;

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

    @Transactional
    public Optional<UserDTO> registerUser(UserDTO uDTO){
        if(uDTO==null){
            return Optional.empty();
        }
        sanityUtil.sanitize(uDTO);
        User user = mappingUtil.mapUserDTOToUser(uDTO);
        User userSaved= userRepository.save(user);
        if(userSaved!=null){
            return Optional.of(mappingUtil.mapUserToUserDTO(userSaved));
        }
        return Optional.empty();
    }

    @Transactional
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

    @Transactional
    public boolean deleteUser(String userId){
        if(userId.isEmpty()||userId.isBlank()){
            return false;
        }
        Long uId = sanityUtil.sanitizeString(userId);
        try{
            userRepository.deleteByUserName(uId);
            return true;
        }catch(Exception e){
            System.out.println("Exception occurred while deleting user.");
        }
        return false;
    }

    @Transactional
    public Optional<UserDTO> updateUser(UserDTO userDTO){
        if(userDTO==null){
            return Optional.empty();
        }
        sanityUtil.sanitize(userDTO);
        User user = mappingUtil.mapUserDTOToUser(userDTO);
        try{
            User uOpt = userRepository.save(user);
            if(uOpt !=null) {
                return Optional.of(mappingUtil.mapUserToUserDTO(uOpt));
            }else{
                return Optional.empty();
            }
        }catch(Exception e){
            System.out.println("Error occurred while updating user.");
        }
        return Optional.empty();
    }
}
