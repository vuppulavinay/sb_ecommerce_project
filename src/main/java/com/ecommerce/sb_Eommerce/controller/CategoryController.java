package com.ecommerce.sb_Eommerce.controller;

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
import org.springframework.web.server.ResponseStatusException;

import com.ecommerce.sb_Eommerce.model.ModelCategory;
import com.ecommerce.sb_Eommerce.service.CategoryService;

import ch.qos.logback.core.joran.spi.HttpUtil.RequestMethod;

import java.util.*;


@RestController
@RequestMapping("/api")
public class CategoryController {
	
	@Autowired
	private CategoryService categoryService;

	
//	or u can used like this also below code
//	public CategoryController(CategoryService categoryService) {
//		this.categoryService = categoryService;
//	}
//	

	
	@GetMapping("/public/categories")
//	@RequestMapping(value="/public/categories",method=RequestMethod.GET)
	public  ResponseEntity<List <ModelCategory>> getAllCategories() {
		List <ModelCategory> categories = categoryService.getAllCategories();
		return  new ResponseEntity<>(categories,HttpStatus.OK);
		
	}
	
	
	@PostMapping("/admin/createcategory")
//	@RequestMapping(value="/admin/createcategory",method=RequestMethod.POST)
	public ResponseEntity<String> createCategories(@RequestBody ModelCategory categoryObj) {
		categoryService.createCategory(categoryObj);
		return new ResponseEntity<>("Successfully added category",HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("/admin/categories/{categoryId}")
//	@RequestMapping(value="/admin/categories/{categoryId}",method=RequestMethod.DELETE)
	public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId){
		try {
			String status = categoryService.deletePartcCategory(categoryId);
//			return new ResponseEntity<>(status,HttpStatus.OK);
//			return  ResponseEntity.ok(status);
			return  ResponseEntity.status(HttpStatus.OK).body(status);
		}catch(ResponseStatusException e) {
			return new ResponseEntity<>(e.getReason(),e.getStatusCode());
		}
		
		
	}
	
	
	@PutMapping("/admin/category/{categoryId}")
//	@RequestMapping(value="/admin/category/{categoryId}",method=RequestMethod.PUT)
	public ResponseEntity<String> updateCategory(@RequestBody ModelCategory categoryObj,@PathVariable Long categoryId){
		
		try {
			ModelCategory savedCategory = categoryService.toupdateCategory(categoryObj,categoryId);
			
			return new ResponseEntity<>("Updated Category with id :"+ categoryId,HttpStatus.OK);
			
		}catch(ResponseStatusException e) {
			return new ResponseEntity<>(e.getReason(),e.getStatusCode());
		}
		
	}
	

}
