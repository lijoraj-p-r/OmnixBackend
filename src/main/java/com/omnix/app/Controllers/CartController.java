package com.omnix.app.Controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.omnix.app.entityies.User;
import com.omnix.app.repositoryies.UserRepository;
import com.omnix.app.services.CartService;

import jakarta.servlet.http.HttpServletRequest;

public class CartController {
	
	
	@PostMapping("/add")
	@CrossOrigin(origins = "http://localhost:5174", allowCredentials = "true")
	public ResponseEntity<Void> addToCart(@RequestBody Map<String, Object> request) {
	    String username = (String) request.get("username");
	    int productId = (int) request.get("productId");

	    // Handle quantity: Default to 1 if not provided
	    int quantity = request.containsKey("quantity") ? (int) request.get("quantity") : 1;

	    // Fetch the user using username
	    User user = userRepository.findByUsername(username)
	            .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

	    // Add the product to the cart
	    cartService.addToCart(user.getUserId(), productId, quantity);
	    return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	
		
	    @Autowired
	    private CartService cartService;

	    @Autowired
	    private UserRepository userRepository;

	    // Fetch all cart items for the user (based on username)
	    @GetMapping("/items")
	    public ResponseEntity<Map<String, Object>> getCartItems(HttpServletRequest request) {
	        // Fetch user by username to get the userId
	        User user = (User) request.getAttribute("authenticatedUser");

	        // Call the service to get cart items for the user
	        Map<String, Object> cartItems = cartService.getCartItems(user.getUserId());
	        return ResponseEntity.ok(cartItems);
	    }
	    
	    
	    @PutMapping("/update")
	    public ResponseEntity<Void> updateCartItemQuantity(@RequestBody Map<String, Object> request) {
	        String username = (String) request.get("username");
	        int productId = (int) request.get("productId");
	        int quantity = (int) request.get("quantity");

	        // Fetch the user using username
	        User user = userRepository.findByUsername(username)
	                .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

	        // Update the cart item quantity
	        cartService.updateCartItemQuantity(user.getUserId(), productId, quantity);
	        return ResponseEntity.status(HttpStatus.OK).build();
	    }
	    
	    
	    @DeleteMapping("/delete")
	    public ResponseEntity<Void> deleteCartItem(@RequestBody Map<String, Object> request) {
	        String username = (String) request.get("username");
	        int productId = (int) request.get("productId");

	        // Fetch the user using username
	        User user = userRepository.findByUsername(username)
	                .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

	        // Delete the cart item
	        cartService.deleteCartItem(user.getUserId(), productId);
	        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	    }
	    
	}

