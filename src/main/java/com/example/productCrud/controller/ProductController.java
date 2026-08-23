package com.example.productCrud.controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.example.productCrud.dto.ProductDto;
import com.example.productCrud.entity.Product;
import com.example.productCrud.service.ProductService;

import lombok.extern.slf4j.Slf4j;


@RestController
@RequestMapping("/products")
@Slf4j
public class ProductController {
	
	@Autowired
	private ProductService service;
	@PostMapping
    public ResponseEntity<Product> insert(@RequestBody ProductDto dto) {
		
        return new ResponseEntity<>(service.insert(dto), HttpStatus.CREATED);
        
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
    	log.info("this is a info..");
    	log.trace("Tracing the data..");
    	log.error("There was an error in your project..");
    	log.warn("Warning...");
    	log.debug("debugging..");
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOne(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id,
                                          @RequestBody ProductDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Product Deleted Successfully");
    }
     
     
}
