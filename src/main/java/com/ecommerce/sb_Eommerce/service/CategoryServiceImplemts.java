package com.ecommerce.sb_Eommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ecommerce.sb_Eommerce.model.ModelCategory;
import com.ecommerce.sb_Eommerce.repositories.modelCategoryRepository;

@Service
public class CategoryServiceImplemts implements CategoryService {
	
	private List <ModelCategory> categories= new ArrayList<>(); 
	
	private Long nextId =(long) 1;
	
	@Autowired
private	modelCategoryRepository modelcategoryRepository;

	@Override
	public List<ModelCategory> getAllCategories() {
		
//		return categories;
		return  modelcategoryRepository.findAll();
	}

	@Override  
	public void createCategory(ModelCategory categoryObj) {
	
		categoryObj.setCategoryId(nextId++);
		
//		categories.add(categoryObj);
		  modelcategoryRepository.save(categoryObj);
	}
	
	@Override
	public String deletePartcCategory(Long categoryId) {
//		List<ModelCategory> categories= modelcategoryRepository.findAll();
		Optional<ModelCategory> categories= modelcategoryRepository.findById(categoryId);
		
		ModelCategory deleteCategory=categories.orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource Not Found")); 
		
		
		
//ModelCategory	category=categories.stream().filter(c->c.getCategoryId().equals(categoryId)).findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource Not Found"));

//categories.remove(category);
		//modelcategoryRepository.delete(category);
modelcategoryRepository.delete(deleteCategory);

		return "Category Succefully removed by"+ categoryId + " was deleted"; 
	}

	@Override
	public ModelCategory toupdateCategory(ModelCategory category, Long categoryId) {
		
//		List<ModelCategory> categories= modelcategoryRepository.findAll();

		Optional<ModelCategory> categories= modelcategoryRepository.findById(categoryId);
//Optional <ModelCategory> optionalCategory=categories.stream().filter(c->c.getCategoryId().equals(categoryId)).findFirst();
		ModelCategory savedCategory=categories.orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Not Found")); 
		category.setCategoryId(categoryId);
		savedCategory =modelcategoryRepository.save(category);
		return savedCategory ;
		
//		if(categories.isPresent()) {
//			 return categories;
//		}else {
	
//	if(optionalCategory.isPresent()) {
//		ModelCategory existingCategory =optionalCategory.get();
//		existingCategory.setCategoryName(category.getCategoryName());
//		ModelCategory savedCategory=modelcategoryRepository.save(existingCategory);
////		return existingCategory;
//		return savedCategory;
//	}else {
//       throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Not Found");
//	}

	}

}
