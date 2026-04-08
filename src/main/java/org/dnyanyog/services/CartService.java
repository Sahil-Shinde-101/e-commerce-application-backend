package org.dnyanyog.services;

import java.util.List;

import org.dnyanyog.dto.CartRequest;
import org.dnyanyog.dto.CartResponse;
import org.dnyanyog.entity.Cart;
import org.dnyanyog.entity.Product;
import org.dnyanyog.entity.Users;
import org.dnyanyog.repository.CartRepository;
import org.dnyanyog.repository.ProductRepository;
import org.dnyanyog.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {

	@Autowired
	UsersRepository userRepo;
	@Autowired
	ProductRepository productRepo;
	@Autowired
	CartRepository cartRepo;
	
	public CartResponse addCart(Long productId, CartRequest cartRequest)
	{
		CartResponse cartResponse = new CartResponse();
		
		Cart cartTable = new Cart();
		
		Users user = userRepo.findById(cartRequest.getUserId())
				.orElseThrow(() -> new RuntimeException("User not found"));
				
		Product product = productRepo.findById(productId)
				.orElseThrow(() -> new RuntimeException("Product not found"));
		
				cartTable.setUser(user);
				cartTable.setProduct(product);
				
				cartTable.setName(cartRequest.getName());
				cartTable.setCategory(cartRequest.getCategory());
				cartTable.setPrice(cartRequest.getPrice());
				cartTable.setImage(cartRequest.getImage());
				cartTable.setAverageRating(cartRequest.getAverageRating());
				cartTable.setReviewCount(cartRequest.getReviewCount());
				cartTable.setQuantity(cartRequest.getQuantity());
				cartTable.setTotalPrice(cartRequest.getPrice());
				
				cartRepo.save(cartTable);
				
				cartResponse.setStatus("Success");
				cartResponse.setMessage("Product added to cart");
				
				return cartResponse;
		
	}
	
	public List<CartResponse> getCart(Long userId)
	{
		CartResponse cartResponse = new CartResponse();
		
		Users user = userRepo.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found"));
				
		List<Cart> cartData = cartRepo.findByUser_UserId(userId);
		
		return cartData.stream().map(w -> {
			
			CartResponse res = new CartResponse();
			
			res.setProductId(w.getProduct().getId());
			res.setName(w.getName());
			res.setCategory(w.getCategory());
			res.setPrice(w.getPrice());
			res.setImage(w.getImage());
			res.setQuantity(w.getQuantity());
			res.setTotalPrice(w.getTotalPrice());
			
			return res;
		}).toList();
	}
	
	public CartResponse updateQuantity(Long productId, CartRequest cartRequest)
	{
	    CartResponse cartResponse = new CartResponse();

	    Cart cart = cartRepo.findByUser_UserIdAndProduct_Id(
	        cartRequest.getUserId(), productId
	    );

	    if(cart == null) {
	        throw new RuntimeException("Cart item not found");
	    }

	    cart.setQuantity(cartRequest.getQuantity());
	    cart.setTotalPrice(cartRequest.getQuantity() * cart.getPrice());

	    cartRepo.save(cart);

	    cartResponse.setStatus("Success");
	    cartResponse.setMessage("Quantity updated.");

	    return cartResponse;
	}
}
