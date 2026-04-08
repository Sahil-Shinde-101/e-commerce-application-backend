package org.dnyanyog.dto;

import org.springframework.stereotype.Component;

@Component
public class CartResponse {

	    private String status;
	    
	    private String message;
	    
	    private String name;
	    
	    private String category;
	    
	    private Double price;
	    
	    private String image;
	    
	    private Long productId;
	    
	    private int quantity;
	    
	    private Double totalPrice;
	    
	    

		public Double getTotalPrice() {
			return totalPrice;
		}

		public void setTotalPrice(Double totalPrice) {
			this.totalPrice = totalPrice;
		}

		public int getQuantity() {
			return quantity;
		}

		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}

		public Double getPrice() {
			return price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}

		

		public String getImage() {
			return image;
		}

		public void setImage(String image) {
			this.image = image;
		}

		public Long getProductId() {
			return productId;
		}

		public void setProductId(Long productId) {
			this.productId = productId;
		}
	    
	    
}
