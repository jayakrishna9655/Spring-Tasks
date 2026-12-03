package com.jai.productManagement.Service;

import java.util.List; 
import org.springframework.stereotype.Service;

import com.jai.productManagement.Entity.ProductPageResponse;
import com.jai.productManagement.Entity.productEntity;
import com.jai.productManagement.ExceptionHandler.ProductNotFoundException;
import com.jai.productManagement.Repository.productRepository;
import com.jai.productManagement.dto.ProductRequestDTO;
import com.jai.productManagement.dto.ProductResponseDTO;

import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.jai.productManagement.Entity.productEntity;

@Service
public class productService {
	
	private final productRepository repo;
	
	public productService(productRepository repo) {
		this.repo=repo;
	}
	
	private ProductResponseDTO toResponseDTO(productEntity entity) {
	    return new ProductResponseDTO(
	            entity.getId(),
	            entity.getName(),
	            entity.getPrice(),
	            entity.getQuantity()
	    );
	}
	
	public ProductResponseDTO saveProducts(ProductRequestDTO request) {
	    productEntity entity = new productEntity();
	    entity.setName(request.getName());
	    entity.setPrice(request.getPrice());
	    entity.setQuantity(request.getQuantity());

	    productEntity saved = repo.save(entity);
	    return toResponseDTO(saved);
	}

	public List<ProductResponseDTO> getAllProducts() {
		return repo.findAll().stream().map(this::toResponseDTO).toList();
	}

	public ProductResponseDTO getProductsById(Long id) {
		 productEntity entity =  repo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
		 return toResponseDTO(entity);
	}

	public Boolean deleteProductsById(Long id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
			return true;
		}
		return false;
		 
	}

	public ProductResponseDTO updateProductsById(Long id, ProductRequestDTO newDetails) {
		
		productEntity olddata= repo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
		olddata.setName(newDetails.getName());
	    olddata.setPrice(newDetails.getPrice());
	    olddata.setQuantity(newDetails.getQuantity());

	    return toResponseDTO(repo.save(olddata)); 
	}
	
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "name", "price", "quantity");

    public ProductPageResponse searchProducts(String name, int page, int size, String sortBy, String direction) {
        if (page < 0) {
            throw new IllegalArgumentException("page must be >= 0");
        }
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("size must be between 1 and 100");
        }
        String sortField = ALLOWED_SORT_FIELDS.contains(sortBy) ? sortBy : "id";
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortField).descending()
                : Sort.by(sortField).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        String keyword = name == null ? "" : name.trim();

        Page<productEntity> result = repo.searchByName(keyword, pageable);

        List<ProductResponseDTO> items = result.getContent()
                .stream()
                .map(this::toResponseDTO)
                .toList();

        return new ProductPageResponse(
                items,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isLast()
        );
    }
	
}
