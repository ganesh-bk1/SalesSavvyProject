package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5174", allowCredentials = "true")
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // The filter puts the logged-in user on every request
    private User currentUser(HttpServletRequest request) {
        return (User) request.getAttribute("authenticatedUser");
    }

    @GetMapping("/items/count")
    public ResponseEntity<Integer> getCartItemCount(HttpServletRequest request) {
        int count = cartService.getCartItemCount(currentUser(request).getUserId());
        return ResponseEntity.ok(count);
    }

    @GetMapping("/items")
    public ResponseEntity<Map<String, Object>> getCartItems(HttpServletRequest request) {
        Map<String, Object> cartItems = cartService.getCartItems(currentUser(request).getUserId());
        return ResponseEntity.ok(cartItems);
    }

    @PostMapping("/add")
    public ResponseEntity<Void> addToCart(@RequestBody Map<String, Object> body,
                                          HttpServletRequest request) {
        int productId = (int) body.get("productId");
        int quantity = body.containsKey("quantity") ? (int) body.get("quantity") : 1;

        cartService.addToCart(currentUser(request).getUserId(), productId, quantity);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/update")
    public ResponseEntity<Void> updateCartItemQuantity(@RequestBody Map<String, Object> body,
                                                       HttpServletRequest request) {
        int productId = (int) body.get("productId");
        int quantity = (int) body.get("quantity");

        cartService.updateCartItemQuantity(currentUser(request).getUserId(), productId, quantity);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteCartItem(@RequestBody Map<String, Object> body,
                                               HttpServletRequest request) {
        int productId = (int) body.get("productId");

        cartService.deleteCartItem(currentUser(request).getUserId(), productId);
        return ResponseEntity.noContent().build();
    }
    
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleStockError(IllegalStateException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}