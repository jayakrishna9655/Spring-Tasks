package com.jai.productManagement.Controller;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jai.productManagement.Entity.ProductPageResponse;
import com.jai.productManagement.Entity.productEntity;
import com.jai.productManagement.ExceptionHandler.ProductNotFoundException;
import com.jai.productManagement.Repository.productRepository;
import com.jai.productManagement.Service.productService;
import com.jai.productManagement.dto.ProductRequestDTO;
import com.jai.productManagement.dto.ProductResponseDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class productController {
	
	@Autowired
	productService service;
	
	@GetMapping("/")
	public String sayHello() {
		return "Hi Jai";
	}
	
	@PostMapping("/products")
	public ResponseEntity<ProductResponseDTO> saveProducts(@Valid @RequestBody ProductRequestDTO proEntity) {
		
		return ResponseEntity.status(HttpStatus.CREATED).body(service.saveProducts(proEntity));
		
	}
	
	@GetMapping("/products")
	public List<ProductResponseDTO> getAllProducts() {
		return service.getAllProducts();
	}
	
	@GetMapping("/products/{ID}")
	public ResponseEntity<ProductResponseDTO> getProductsById(@PathVariable("ID") Long id) {
			return ResponseEntity.ok(service.getProductsById(id));
	}
	
	@PutMapping("/products/{ID}")
	public ResponseEntity<ProductResponseDTO> updateProductsById(@PathVariable("ID") Long id,@Valid @RequestBody ProductRequestDTO proEntity){
		return ResponseEntity.ok(service.updateProductsById(id,proEntity));
	}
	
	@DeleteMapping("/products/{ID}")
	public ResponseEntity<Void> deleteProductsById(@PathVariable("ID") Long id) {
		
		Boolean ischeck = service.deleteProductsById(id);
		
		if(ischeck) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
		
	}
	
    @GetMapping("/products/search")
    public ResponseEntity<ProductPageResponse> searchProducts(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(service.searchProducts(name, page, size, sortBy, direction));
    }
	
	
}
