package com.example.sixx.services.customer.cart;

import com.example.sixx.dto.AddProductInCartDTO;
import com.example.sixx.entity.CartItemsEntity;
import com.example.sixx.entity.OrderEntity;
import com.example.sixx.entity.ProductEntity;
import com.example.sixx.entity.UserEntity;
import com.example.sixx.enums.OrderStatus;
import com.example.sixx.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CartItemsRepository cartItemsRepository;
    @Autowired
     private OrderRepository orderRepository;

    public ResponseEntity<?> addProductToCart(AddProductInCartDTO addProductInCartDTO){

        OrderEntity activeOrder = orderRepository.findByUserIdAndOrderStatus(addProductInCartDTO.getUserId(), OrderStatus.Pending);

        Optional<ProductEntity> optionalProduct = productRepository.findById(addProductInCartDTO.getProductId());
        Optional<UserEntity> optionalUser = userRepository.findById(addProductInCartDTO.getUserId());

        if (optionalProduct.isPresent() && optionalUser.isPresent()) {

            // Create new cart item
            CartItemsEntity cart = new CartItemsEntity();
            cart.setProduct(optionalProduct.get());
            cart.setPrice(optionalProduct.get().getPrice());
            cart.setQuantity(1L);
            cart.setUser(optionalUser.get());
            cart.setOrder(activeOrder);

            CartItemsEntity updatedCart = cartItemsRepository.save(cart);

            activeOrder.setTotalAmount((long) (activeOrder.getTotalAmount() + cart.getPrice()));
            activeOrder.setAmount((long) (activeOrder.getAmount() + cart.getPrice()));
            activeOrder.getCartItems().add(cart);

            // Save updated order
            orderRepository.save(activeOrder);

            return ResponseEntity.status(HttpStatus.CREATED).body(cart);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User or product not found");
        }
        }

}

