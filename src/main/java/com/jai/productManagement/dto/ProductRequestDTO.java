package com.jai.productManagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class ProductRequestDTO {

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	@NotBlank(message = "Name cannot be empty")
	private String name;
	
	@Positive(message = "Price must be greater than zero")
	private Double price;
	
	@Min(value = 0,message = "Stock count cannot be negative")
	private int quantity;	

}
