package com.example.sixx.services.customer.cart;

import aj.org.objectweb.asm.Opcodes;
import com.example.sixx.dto.AddProdutInCartDTO;
import com.example.sixx.entity.CartItemsEntity;
import com.example.sixx.entity.OrderEntity;
import com.example.sixx.enums.OrderStatus;
import com.example.sixx.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CartItemsRepository cartItemsRepository;
    @Autowired
    private UserRepository userRepository;



    public ResponseEntity<> addProductToCart(AddProdutInCartDTO addProdutInCartDTO){
        OrderEntity orderEntity = OrderRepository.findByUserIdStatus(
                addProdutInCartDTO.getUserId(),
                OrderStatus.Pending
        ).orElseThrow(() -> new RuntimeException("Order not found"));

        Opctions<CartItemsEntity> opctionalCartItems= cartItemsRepository.findByProductIdAndOrderIdAndId(addProdutInCartDTO.getProductId(),
                        orderEntity.getId())
                .orElse(new CartItemsEntity());
    }
}
