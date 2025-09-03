package com.Pratyagra.User_Service.Controllers;

import com.Pratyagra.User_Service.DTO.LoginRequestDTO;
import com.Pratyagra.User_Service.DTO.UserDTO;
import com.Pratyagra.User_Service.Services.UserService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service = service;
    }
    @PostMapping("/register")
    public ResponseEntity<UserDTO>registerUser(@RequestBody UserDTO userDTO){
        Optional<UserDTO> opt = service.registerUser(userDTO);
        if(opt.isPresent()){
            return ResponseEntity.ok(opt.get());
        }
        return ResponseEntity.internalServerError().build();
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO>loginUser(@RequestBody LoginRequestDTO request){
        Optional<UserDTO> opt = service.loginUser(request.getUserName(),request.getPassword());
        if(opt.isPresent()){
            return ResponseEntity.ok(opt.get());
        }
        return ResponseEntity.internalServerError().build();
    }

    @DeleteMapping("/deleteUser/{userId}")
    public ResponseEntity<String>deleteUser(@PathVariable("userId") String userId){
        boolean isDeleted = service.deleteUser(userId);
        if(isDeleted){
            return ResponseEntity.ok("User successfully deleted.");
        }
        return ResponseEntity.internalServerError().build();
    }

    @PutMapping("/updateUser")
    public ResponseEntity<UserDTO>updateUser(@RequestBody UserDTO userDTO){
        Optional<UserDTO>opt = service.updateUser(userDTO);
        if(opt.isPresent()){
            return ResponseEntity.ok(opt.get());
        }
        return ResponseEntity.internalServerError().build();
    }
}
