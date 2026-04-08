package org.dnyanyog.controller;

import java.util.List;

import org.dnyanyog.dto.CartRequest;
import org.dnyanyog.dto.CartResponse;
import org.dnyanyog.services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController {
	
	@Autowired
	CartService cartService;

	@PostMapping(path = "api/product/{productId}/cart")
	public CartResponse addCart(
			@PathVariable Long productId,
			@RequestBody CartRequest cartRequest)
	{
		return cartService.addCart(productId, cartRequest);
	}
	
	@GetMapping(path = "api/product/{userId}/cart")
	public List<CartResponse> getCart(@PathVariable Long userId)
	{
		return cartService.getCart(userId);
	}
	
	@PutMapping(path = "api/product/{productId}/cart")
	public CartResponse updateQuantity(
			@PathVariable Long productId,
			@RequestBody CartRequest cartRequest)
	{
		return cartService.updateQuantity(productId, cartRequest);
	}
}
