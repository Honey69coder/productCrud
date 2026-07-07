package com.example.productCrud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.productCrud.dto.ProductDto;
import com.example.productCrud.entity.Product;
import com.example.productCrud.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;

	public Product insert(ProductDto dto) {
		Product pro = new Product();
		pro.setName(dto.getName());
		pro.setPrice(dto.getPrice());
		pro.setRating(dto.getRating());
		pro.setCategory(dto.getCategory());
		pro.setStock(dto.getStock());

		return repo.save(pro);

	}

	public List<Product> getAll() {
		return repo.findAll();
	}

	public Product getOne(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("Product Not Foud..."));
	}

	public Product update(Long id, ProductDto dto) {
		Product product = repo.findById(id).orElseThrow(() -> new RuntimeException("Product Not Found..."));
		product.setName(dto.getName());
		product.setPrice(dto.getPrice());
		product.setRating(dto.getRating());
		product.setCategory(dto.getCategory());
		product.setStock(dto.getStock());

		return repo.save(product);
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}
	

}
