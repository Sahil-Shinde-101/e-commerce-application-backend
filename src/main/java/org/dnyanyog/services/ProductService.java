package org.dnyanyog.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.dnyanyog.dto.ProductResponse;
import org.dnyanyog.dto.ReviewResponse;
import org.dnyanyog.entity.Product;
import org.dnyanyog.entity.ProductSpec;
import org.dnyanyog.entity.ProductTag;
import org.dnyanyog.entity.Review;
import org.dnyanyog.repository.ProductRepository;
import org.dnyanyog.repository.ProductSpecRepository;
import org.dnyanyog.repository.ProductTagRepository;
import org.dnyanyog.repository.ReviewRepository;
import org.dnyanyog.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository productRepo;
	@Autowired
	ProductSpecRepository productSpecRepository;
	@Autowired
	ProductTagRepository productTagRepository;
	@Autowired
	ReviewRepository reviewRepo;
	@Autowired
	UsersRepository usersRepo;
	
	
	public List<Product> getAllProducts()
	{
		return productRepo.findAll();
	}
	
	public ProductResponse getProductDetails(Long id)
	{
		Optional<Product> productData = productRepo.findById(id);
		
		ProductResponse productResponse = new ProductResponse();
		
		if(productData.isEmpty())
		{
			productResponse.setStatus("Unsuccess");
			productResponse.setMessage("Product Not Found.");
		}
		else
		{
			Product product = productData.get();
			
			List<ProductSpec> specs = productSpecRepository.findByProductId(id);
			List<ProductTag> tags = productTagRepository.findByProductId(id);
			List<Review> reviews = reviewRepo.findByProductId(id);
			
			productResponse.setStatus("Success");
			productResponse.setMessage("Product Found.");
			
			productResponse.setId(product.getId());
			productResponse.setName(product.getName());
			productResponse.setPrice(product.getPrice());
			productResponse.setCategory(product.getCategory());
			productResponse.setImage(product.getImage());
			productResponse.setAverageRating(product.getAverageRating());
			productResponse.setReviewCount(product.getReviewCount());
			productResponse.setDescription(product.getDescription());
			
			Map<String, String> specsMap = specs.stream()
				    .collect(Collectors.toMap(
				        ProductSpec::getSpecKey,
				        ProductSpec::getSpecValue,
				        (existing, replacement) -> existing
				    ));
			productResponse.setSpecs(specsMap);
			
			 List<String> tagList = tags.stream()
			            .map(ProductTag::getTag)
			            .toList();

			 productResponse.setTags(tagList);
			 
			 List<ReviewResponse> reviewResponses = reviews.stream()
			     .map(r -> {
			         ReviewResponse rr = new ReviewResponse();

			         rr.setId(r.getId());
			         rr.setUserId(r.getUser().getUserId());
			         rr.setName(r.getName());
			         rr.setRating(r.getRating());
			         rr.setReview(r.getReview());
			         rr.setCreatedAt(LocalDate.now());
			         return rr;
			     })
			     .toList();
			 productResponse.setReviews(reviewResponses);
			 
			
			
		}
		return productResponse;
	}
 
}
