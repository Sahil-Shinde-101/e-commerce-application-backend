package org.dnyanyog.repository;

import java.util.List;
import java.util.Optional;

import org.dnyanyog.entity.Users;
import org.dnyanyog.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Component
public interface WishlistRepository extends JpaRepository<Wishlist,Long>{

	List<Wishlist> findByUser_UserId(Long userId);
}
