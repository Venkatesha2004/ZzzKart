package com.digital.app.userrepositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.digital.app.entites.Cart_items;

import jakarta.transaction.Transactional;

@Repository
public interface CartItemRepository extends JpaRepository<Cart_items, Integer> {
	@Query("SELECT c FROM Cart_items c WHERE c.user.userId = :userId AND c.product.productId = :productId")
	public Optional<Cart_items> findByUserAndProduct(int userId, int productId);

	@Query("SELECT c FROM Cart_items c JOIN FETCH c.product p LEFT JOIN FETCH ProductImage pi ON p.productId = pi.product.productId WHERE c.user.userId = :userId")
	public List<Cart_items> findCartItemsWithProductDetails(int userId);

	@Query("UPDATE Cart_items c SET c.quantity = :quantity WHERE c.id = :cartItemId")
	void updateCartItemQuantity(int cartItemId, int quantity);

	@Modifying
    @Transactional
    @Query("DELETE FROM Cart_items c WHERE c.user.userId = :userId AND c.product.productId = :productId")
    void deleteCartItem(int userId, int productId);
	
	@Query("Select Coalesce(sum(c.quantity),0) from Cart_items c where c.user.userId = :userId")
	int countTotalItems(int userId);
	
	
	@Modifying
	@Transactional
	@Query("DELETE FROM Cart_items c Where c.user.userId=:userId")
	void deleteAllCartItemsByUserId(int userId);
}
