package com.a2z.controller;

import com.a2z.dto.AddressRequest;
import com.a2z.model.Address;
import com.a2z.model.User;
import com.a2z.service.AddressService;
import com.a2z.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final AddressService addressService;

    @GetMapping("/profile")
    public ResponseEntity<User> getProfile(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        User user = userService.getUserById(userId);
        user.setPassword(null); // Don't expose password
        return ResponseEntity.ok(user);
    }

    @PutMapping("/profile")
    public ResponseEntity<User> updateProfile(Authentication auth,
                                               @RequestBody Map<String, String> body) {
        Long userId = (Long) auth.getPrincipal();
        User user = userService.updateProfile(userId, body.get("name"), body.get("phone"));
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/change-password")
    public ResponseEntity<Map<String, String>> changePassword(Authentication auth,
                                                               @RequestBody Map<String, String> body) {
        Long userId = (Long) auth.getPrincipal();
        userService.changePassword(userId, body.get("currentPassword"), body.get("newPassword"));
        return ResponseEntity.ok(Map.of("message", "Password changed successfully"));
    }

    // Address endpoints
    @GetMapping("/addresses")
    public ResponseEntity<List<Address>> getAddresses(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(addressService.getUserAddresses(userId));
    }

    @PostMapping("/addresses")
    public ResponseEntity<Address> createAddress(Authentication auth,
                                                  @Valid @RequestBody AddressRequest request) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(addressService.createAddress(userId, request));
    }

    @PutMapping("/addresses/{id}")
    public ResponseEntity<Address> updateAddress(Authentication auth,
                                                  @PathVariable Long id,
                                                  @Valid @RequestBody AddressRequest request) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(addressService.updateAddress(userId, id, request));
    }

    @DeleteMapping("/addresses/{id}")
    public ResponseEntity<Void> deleteAddress(Authentication auth, @PathVariable Long id) {
        Long userId = (Long) auth.getPrincipal();
        addressService.deleteAddress(userId, id);
        return ResponseEntity.ok().build();
    }
}
