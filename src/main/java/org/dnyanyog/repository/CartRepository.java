package org.dnyanyog.repository;

import java.util.List;

import org.dnyanyog.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Component
public interface CartRepository extends JpaRepository<Cart,Long>{

	List<Cart> findByUser_UserId(Long userId);
	
	Cart findByUser_UserIdAndProduct_Id(Long userId, Long productId);
}
