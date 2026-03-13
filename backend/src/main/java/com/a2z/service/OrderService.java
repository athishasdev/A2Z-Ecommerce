package com.a2z.service;

import com.a2z.dto.OrderRequest;
import com.a2z.exception.BadRequestException;
import com.a2z.exception.ResourceNotFoundException;
import com.a2z.model.*;
import com.a2z.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final AddressRepository addressRepository;

    /**
     * Create order from cart items. Validates stock, decrements it,
     * creates order + order items, then clears the cart.
     */
    @Transactional
    public Order createOrder(Long userId, OrderRequest request) {
        // Validate address belongs to user
        Address address = addressRepository.findById(request.getAddressId())
                .orElseThrow(() -> new ResourceNotFoundException("Address not found"));
        if (!address.getUserId().equals(userId)) {
            throw new BadRequestException("Address does not belong to you");
        }

        // Get cart items
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new BadRequestException("Cart is empty"));
        List<CartItem> cartItems = cartItemRepository.findByCartIdAndSavedForLaterFalse(cart.getId());

        if (cartItems.isEmpty()) {
            throw new BadRequestException("Cart is empty");
        }

        // Calculate total and validate stock
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (CartItem ci : cartItems) {
            Product product = productRepository.findById(ci.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
            if (product.getStock() < ci.getQuantity()) {
                throw new BadRequestException("Insufficient stock for: " + product.getName());
            }
            totalPrice = totalPrice.add(product.getPrice().multiply(BigDecimal.valueOf(ci.getQuantity())));
        }

        // Create order
        Order order = Order.builder()
                .userId(userId)
                .addressId(request.getAddressId())
                .totalPrice(totalPrice)
                .orderStatus("CONFIRMED")
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus("COMPLETED")
                .build();
        order = orderRepository.save(order);

        // Create order items and decrement stock
        for (CartItem ci : cartItems) {
            Product product = productRepository.findById(ci.getProductId()).get();

            OrderItem orderItem = OrderItem.builder()
                    .orderId(order.getId())
                    .productId(ci.getProductId())
                    .quantity(ci.getQuantity())
                    .price(product.getPrice())
                    .build();
            orderItemRepository.save(orderItem);

            // Decrement stock
            product.setStock(product.getStock() - ci.getQuantity());
            productRepository.save(product);
        }

        // Clear cart (only non-saved-for-later items)
        cartItemRepository.deleteAll(cartItems);

        return order;
    }

    public Page<Order> getUserOrders(Long userId, int page, int size) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId, PageRequest.of(page, size));
    }

    public Order getOrderById(Long orderId, Long userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        if (!order.getUserId().equals(userId)) {
            throw new BadRequestException("Order does not belong to you");
        }
        return order;
    }

    public List<OrderItem> getOrderItems(Long orderId) {
        return orderItemRepository.findByOrderId(orderId);
    }

    // Admin methods
    public Page<Order> getAllOrders(int page, int size) {
        return orderRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, size));
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        order.setOrderStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }
}
