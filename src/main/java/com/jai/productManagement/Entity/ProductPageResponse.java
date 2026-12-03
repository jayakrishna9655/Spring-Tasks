package com.jai.productManagement.Entity;
import java.util.List;

import com.jai.productManagement.dto.ProductResponseDTO;
public class ProductPageResponse {

//	    private List<productEntity> content;
	    private int pageNumber;
	    private int pageSize;
	    private long totalElements;
	    private int totalPages;
	    private boolean last;

	    private List<ProductResponseDTO> content;
	    
	    public ProductPageResponse(List<ProductResponseDTO> content, int pageNumber, int pageSize,
	                               long totalElements, int totalPages, boolean last) {
	        this.content = content;
	        this.pageNumber = pageNumber;
	        this.pageSize = pageSize;
	        this.totalElements = totalElements;
	        this.totalPages = totalPages;
	        this.last = last;
	    }
	    public List<ProductResponseDTO> getContent() { return content; }
//	    public List<productEntity> getContent() { return content; }
	    public int getPageNumber() { return pageNumber; }
	    public int getPageSize() { return pageSize; }
	    public long getTotalElements() { return totalElements; }
	    public int getTotalPages() { return totalPages; }
	    public boolean isLast() { return last; }
}
