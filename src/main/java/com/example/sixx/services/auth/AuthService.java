package com.example.sixx.services.auth;

import com.example.sixx.dto.SignUpDTO;
import com.example.sixx.dto.UserDTO;
import com.example.sixx.dto.loginDTO;
import com.example.sixx.entity.OrderEntity;
import com.example.sixx.entity.UserEntity;
import com.example.sixx.enums.OrderStatus;
import com.example.sixx.repo.OrderRepository;
import com.example.sixx.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OrderRepository OrderRepository;
    public UserDTO createUser(SignUpDTO dto){

        UserEntity newUser=new UserEntity();

        newUser.setName(dto.getName());
        newUser.setEmail(dto.getEmail());
        newUser.setPassword(dto.getPassword());

        UserEntity createdUser=userRepository.save(newUser);


        OrderEntity newOrder=new OrderEntity();
        newOrder.setAmount(0L);
        newOrder.setTotalAmount(0L);
        newOrder.setDiscount(0L);
        newOrder.setOrderStatus(OrderStatus.Pending);
        newOrder.setUser(createdUser);
        OrderRepository.save(newOrder);


        UserDTO userDto=new UserDTO();
        userDto.setId(createdUser.getId());
        userDto.setName(createdUser.getName());
        userDto.setEmail(createdUser.getEmail());
        userDto.setPassword(createdUser.getPassword());

        return userDto;
    }
//    public UserDTO loginService(loginDTO dto){
//        UserEntity user= new  userRepository.findByEmail(dto.getEmail());
//        return user;
//    }

}
