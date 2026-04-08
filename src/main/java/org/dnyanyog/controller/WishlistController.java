package org.dnyanyog.controller;

import java.util.List;

import org.dnyanyog.dto.WishlistRequest;
import org.dnyanyog.dto.WishlistResponse;
import org.dnyanyog.services.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WishlistController {
	
	@Autowired
	WishlistService wishlistService;

	@PostMapping(path = "api/product/{productId}/wishlist")
	public WishlistResponse addWishlist(
			@PathVariable Long productId,
			@RequestBody WishlistRequest wishlistRequest)
	{
		return wishlistService.addWishlist(productId, wishlistRequest);
	}
	
	@GetMapping(path = "api/product/{userId}/wishlist")
	public List<WishlistResponse> getWishlist(@PathVariable Long userId)
	{
		return wishlistService.getWishlist(userId);
	}
}
