package com.a2z.controller;

import com.a2z.dto.CartItemRequest;
import com.a2z.model.CartItem;
import com.a2z.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getCart(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(Authentication auth,
                                              @Valid @RequestBody CartItemRequest request) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(cartService.addToCart(userId, request.getProductId(), request.getQuantity()));
    }

    @PutMapping("/update/{itemId}")
    public ResponseEntity<CartItem> updateItem(Authentication auth,
                                                @PathVariable Long itemId,
                                                @RequestParam int quantity) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(cartService.updateCartItem(userId, itemId, quantity));
    }

    @DeleteMapping("/remove/{itemId}")
    public ResponseEntity<Void> removeItem(Authentication auth, @PathVariable Long itemId) {
        Long userId = (Long) auth.getPrincipal();
        cartService.removeFromCart(userId, itemId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/save-for-later/{itemId}")
    public ResponseEntity<CartItem> saveForLater(Authentication auth, @PathVariable Long itemId) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(cartService.toggleSaveForLater(userId, itemId));
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> getCartCount(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(Map.of("count", cartService.getCartCount(userId)));
    }
}
