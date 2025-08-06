package com.sample.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.entity.Product;
import com.sample.service.InventoryService;

@RestController
@RequestMapping("/app")
public class InventoryController {

	//controller needs service dependency
	
	@Autowired
	private InventoryService service;
	
	
	//WebService/REST API
	//1.WebService For Insert
	
	@PostMapping("/insert")
	public ResponseEntity<Product> saveData(@RequestBody Product p) {
		
		Product p1 = service.saveData(p);
		return ResponseEntity.ok(p1);
	}
	
	//2.WebService For read all products
	@GetMapping("/readall")
	public List<Product> readAllProducts() {
		
		List<Product>allProducts=service.readAllProducts();
		return allProducts;
	}
	
	//webService for read one product
	//3.WebService For delete a product
	@DeleteMapping("/delete/{pno}")
	public void deleteOneProduct(@PathVariable int pno) {
		service.deleteProduct(pno);
	}
	//4.WebService For update a product
	@PutMapping("/update/{pno}")
	public Product updateProduct(@PathVariable int pno,@RequestBody Product np) {
		
		Product updateProduct = service.updateProduct(pno, np);
		return updateProduct;
	}
}
