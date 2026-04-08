package org.dnyanyog.services;

import org.dnyanyog.entity.Product;
import org.dnyanyog.entity.Users;

import java.util.List;
import java.util.Optional;

import org.dnyanyog.dto.WishlistRequest;
import org.dnyanyog.dto.WishlistResponse;
import org.dnyanyog.entity.Wishlist;
import org.dnyanyog.repository.ProductRepository;
import org.dnyanyog.repository.UsersRepository;
import org.dnyanyog.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WishlistService {
	
	@Autowired
	UsersRepository userRepo;
	@Autowired
	ProductRepository productRepo;
	@Autowired
	WishlistRepository wishlistRepo;

	public WishlistResponse addWishlist(Long productId, WishlistRequest wishlistRequest)
	{
		WishlistResponse wishlistResponse = new WishlistResponse();
		
		Wishlist wishlistTable = new Wishlist();
		
		Users user = userRepo.findById(wishlistRequest.getUserId())
		.orElseThrow(() -> new RuntimeException("User not found"));
		
		Product product = productRepo.findById(productId)
		.orElseThrow(() -> new RuntimeException("Product not found"));
		
		wishlistTable.setUser(user);
		wishlistTable.setProduct(product);
		
		wishlistTable.setName(wishlistRequest.getName());
		wishlistTable.setCategory(wishlistRequest.getCategory());
		wishlistTable.setPrice(wishlistRequest.getPrice());
		wishlistTable.setImage(wishlistRequest.getImage());
		wishlistTable.setAverageRating(wishlistRequest.getAverageRating());
		wishlistTable.setReviewCount(wishlistRequest.getReviewCount());
		
		wishlistRepo.save(wishlistTable);
		
		wishlistResponse.setStatus("Success");
		wishlistResponse.setMessage("Product added to wishlist");
		
		return wishlistResponse;
	}
	
	public List<WishlistResponse> getWishlist(Long userId)
	{
        WishlistResponse wishlistResponse = new WishlistResponse();
		
		Users user = userRepo.findById(userId)
		.orElseThrow(() -> new RuntimeException("User not found"));
		
		List<Wishlist> wishlistData = wishlistRepo.findByUser_UserId(userId);
		
		 return wishlistData.stream().map(w -> {
		        WishlistResponse res = new WishlistResponse();
                
		        res.setProductId(w.getProduct().getId());
		        res.setName(w.getName());
		        res.setCategory(w.getCategory());
		        res.setPrice(w.getPrice());
		        res.setImage(w.getImage());
		        res.setAverageRating(w.getAverageRating());
		        res.setReviewCount(w.getReviewCount());

		        return res;
		    }).toList();
		
	}
}
