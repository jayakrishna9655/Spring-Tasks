package com.jai.productManagement.dto;


public class ProductResponseDTO {

	private Long id;
	private String name;
	private Double price;
	private int quantity;	
	
	public ProductResponseDTO(Long id, String name, Double price, int quantity) {
	    this.id = id;
	    this.name = name;
	    this.price = price;
	    this.quantity = quantity;
	}
	public Long getId() { 
		return id; 
	}
	public String getName() {
	    return name;
	}

	public Double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}
}
