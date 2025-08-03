package com.example.sixx.services.auth;

import com.example.sixx.dto.SignUpDTO;
import com.example.sixx.dto.UserDTO;
import com.example.sixx.dto.loginDTO;
import com.example.sixx.entity.UserEntity;
import com.example.sixx.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    public UserDTO createUser(SignUpDTO dto){

        UserEntity newUser=new UserEntity();

        newUser.setName(dto.getName());
        newUser.setEmail(dto.getEmail());
        newUser.setPassword(dto.getPassword());

        UserEntity createdUser=userRepository.save(newUser);

        UserDTO userDto=new UserDTO();
        userDto.setId(createdUser.getId());
        userDto.setEmail(createdUser.getEmail());
        userDto.setPassword(createdUser.getPassword());

        return userDto;
    }
//    public UserDTO loginService(loginDTO dto){
//        UserEntity user= new  userRepository.findByEmail(dto.getEmail());
//        return user;
//    }

}
