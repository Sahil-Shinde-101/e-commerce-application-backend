package org.dnyanyog.repository;

import java.util.List;

import org.dnyanyog.entity.ProductSpec;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Component
public interface ProductSpecRepository extends JpaRepository<ProductSpec,Long>{

	 List<ProductSpec> findByProductId(Long productId);
}
