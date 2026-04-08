package org.dnyanyog.services;

import java.time.LocalDate;
import java.util.Optional;

import org.dnyanyog.dto.ReviewRequest;
import org.dnyanyog.dto.ReviewResponse;
import org.dnyanyog.entity.Product;
import org.dnyanyog.entity.Review;
import org.dnyanyog.entity.Users;
import org.dnyanyog.repository.ProductRepository;
import org.dnyanyog.repository.ReviewRepository;
import org.dnyanyog.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
	
	@Autowired
	ReviewRepository reviewRepo;
	@Autowired
	UsersRepository userRepo;
	@Autowired
	ProductRepository productRepo;
	
	public ReviewResponse postReview(Long productId, ReviewRequest reviewRequest)
	{
	    ReviewResponse reviewResponse = new ReviewResponse();

	    Review reviewTable = new Review();

	    Users user = userRepo.findById(reviewRequest.getUserId())
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    Product product = productRepo.findById(productId)
	            .orElseThrow(() -> new RuntimeException("Product not found"));

	    reviewTable.setUser(user);
	    reviewTable.setProduct(product);

	    reviewTable.setName(reviewRequest.getName());
	    reviewTable.setRating(reviewRequest.getRating());
	    reviewTable.setReview(reviewRequest.getReview());
	    reviewTable.setLikes(0);
	    reviewTable.setCreatedAt(LocalDate.now());

	    reviewRepo.save(reviewTable);

	    reviewResponse.setStatus("Success");
	    reviewResponse.setMessage("Review Added Successfully");

	    return reviewResponse;
	}

}
