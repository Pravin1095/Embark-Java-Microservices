package com.app.ecom.controller;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    CartService cartService;
    @PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader("X-User-ID") String userId,
            @RequestBody CartItemRequest cartItemRequest
            ){
        if(!cartService.addToCart(userId, cartItemRequest)){
return ResponseEntity.badRequest().body("Product out of stock or User not found or Product not found");
        }
        else{
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }


    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeCart(@RequestHeader("X-User-ID") String userId, @PathVariable Long productId){
        boolean deleted = cartService.deleteItemFromCart(userId, productId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();

    }

    @GetMapping
    public ResponseEntity<List<CartItem>> fetchCartItems(@RequestHeader("X-User-ID") String userId){
        return new ResponseEntity<>(cartService.fetchCartItems(userId), HttpStatus.OK);

    }
}
