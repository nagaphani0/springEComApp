package com.example.sixx.controller.customer;

import com.example.sixx.dto.AddProductInCartDTO;
import com.example.sixx.services.customer.cart.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController {

    @Autowired
    private CartService cartService;
    @PostMapping("/addProductToCart")
    public ResponseEntity<?> addProductToCart(@RequestBody AddProductInCartDTO addProductInCartDTO) {

        return cartService.addProductToCart(addProductInCartDTO);


    }

}
