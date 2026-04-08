package org.dnyanyog.repository;

import java.util.List;

import org.dnyanyog.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review,Long> {

	 List<Review> findByProductId(Long productId);
}
