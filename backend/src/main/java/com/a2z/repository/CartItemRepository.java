package com.a2z.repository;

import com.a2z.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCartIdAndSavedForLaterFalse(Long cartId);
    List<CartItem> findByCartIdAndSavedForLaterTrue(Long cartId);
    List<CartItem> findByCartId(Long cartId);
    Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);
    void deleteByCartId(Long cartId);
    long countByCartIdAndSavedForLaterFalse(Long cartId);
}
