package org.dnyanyog.controller;

import java.util.List;

import org.dnyanyog.dto.ProductResponse;
import org.dnyanyog.dto.ReviewRequest;
import org.dnyanyog.dto.ReviewResponse;
import org.dnyanyog.entity.Product;
import org.dnyanyog.services.ProductService;
import org.dnyanyog.services.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	@Autowired
	ReviewService reviewService;
	
	@GetMapping(path = "api/product")
	public List<Product> getAllProducts()
	{
		return productService.getAllProducts();
	}
	
	@GetMapping(path = "api/product/{id}")
	public ProductResponse getProductDetails(@PathVariable Long id)
	{
		return productService.getProductDetails(id);
	}
	
	@PostMapping(path = "api/product/{productId}/reviews")
	public ReviewResponse postReview(
	        @PathVariable Long productId,
	        @RequestBody ReviewRequest reviewRequest
	) {
	    return reviewService.postReview(productId, reviewRequest);
	}
}
