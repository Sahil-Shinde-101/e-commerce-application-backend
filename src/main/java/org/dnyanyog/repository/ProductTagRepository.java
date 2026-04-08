package org.dnyanyog.repository;

import java.util.List;

import org.dnyanyog.entity.ProductTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Component
public interface ProductTagRepository extends JpaRepository<ProductTag,Long> {

	List<ProductTag> findByProductId(Long productId);
}
