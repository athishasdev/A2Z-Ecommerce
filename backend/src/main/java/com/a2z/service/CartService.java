package com.a2z.service;

import com.a2z.exception.BadRequestException;
import com.a2z.exception.ResourceNotFoundException;
import com.a2z.model.Cart;
import com.a2z.model.CartItem;
import com.a2z.model.Product;
import com.a2z.repository.CartItemRepository;
import com.a2z.repository.CartRepository;
import com.a2z.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    /**
     * Get or create cart for the given user.
     */
    private Cart getOrCreateCart(Long userId) {
        return cartRepository.findByUserId(userId)
                .orElseGet(() -> cartRepository.save(Cart.builder().userId(userId).build()));
    }

    /**
     * Get all cart items (not saved for later).
     */
    public Map<String, Object> getCart(Long userId) {
        Cart cart = getOrCreateCart(userId);
        List<CartItem> items = cartItemRepository.findByCartIdAndSavedForLaterFalse(cart.getId());
        List<CartItem> savedItems = cartItemRepository.findByCartIdAndSavedForLaterTrue(cart.getId());

        Map<String, Object> result = new HashMap<>();
        result.put("cartId", cart.getId());
        result.put("items", items);
        result.put("savedForLater", savedItems);
        result.put("itemCount", items.size());
        return result;
    }

    /**
     * Add an item to the cart. If it already exists, increase quantity.
     */
    @Transactional
    public CartItem addToCart(Long userId, Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getStock() < quantity) {
            throw new BadRequestException("Not enough stock available");
        }

        Cart cart = getOrCreateCart(userId);
        Optional<CartItem> existing = cartItemRepository.findByCartIdAndProductId(cart.getId(), productId);

        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + quantity);
            item.setSavedForLater(false);
            return cartItemRepository.save(item);
        }

        CartItem item = CartItem.builder()
                .cartId(cart.getId())
                .productId(productId)
                .quantity(quantity)
                .build();
        return cartItemRepository.save(item);
    }

    /**
     * Update cart item quantity.
     */
    @Transactional
    public CartItem updateCartItem(Long userId, Long itemId, int quantity) {
        Cart cart = getOrCreateCart(userId);
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        if (!item.getCartId().equals(cart.getId())) {
            throw new BadRequestException("Item does not belong to your cart");
        }

        if (quantity <= 0) {
            cartItemRepository.delete(item);
            return null;
        }

        item.setQuantity(quantity);
        return cartItemRepository.save(item);
    }

    /**
     * Remove item from cart.
     */
    @Transactional
    public void removeFromCart(Long userId, Long itemId) {
        Cart cart = getOrCreateCart(userId);
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        if (!item.getCartId().equals(cart.getId())) {
            throw new BadRequestException("Item does not belong to your cart");
        }
        cartItemRepository.delete(item);
    }

    /**
     * Toggle save for later.
     */
    @Transactional
    public CartItem toggleSaveForLater(Long userId, Long itemId) {
        Cart cart = getOrCreateCart(userId);
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        if (!item.getCartId().equals(cart.getId())) {
            throw new BadRequestException("Item does not belong to your cart");
        }

        item.setSavedForLater(!item.getSavedForLater());
        return cartItemRepository.save(item);
    }

    /**
     * Get count of items in cart (not saved for later).
     */
    public long getCartCount(Long userId) {
        Cart cart = getOrCreateCart(userId);
        return cartItemRepository.countByCartIdAndSavedForLaterFalse(cart.getId());
    }

    /**
     * Clear cart (used after order placement).
     */
    @Transactional
    public void clearCart(Long userId) {
        Cart cart = getOrCreateCart(userId);
        List<CartItem> items = cartItemRepository.findByCartIdAndSavedForLaterFalse(cart.getId());
        cartItemRepository.deleteAll(items);
    }
}
