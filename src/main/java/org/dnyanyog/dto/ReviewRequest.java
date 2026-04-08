package org.dnyanyog.dto;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;

@Component
public class ReviewRequest {
	
	private Long userId;

	private String name;
	
    private int rating;
    
	private String review;
	
	

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getReview() {
		return review;
	}

	public void setReview(String review) {
		this.review = review;
	}
	
	
}
