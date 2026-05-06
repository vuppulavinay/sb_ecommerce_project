package com.ecommerce.sb_Eommerce.service;

import java.util.*;

import com.ecommerce.sb_Eommerce.model.ModelCategory;

public interface CategoryService {
	
List <ModelCategory> getAllCategories();

void createCategory(ModelCategory category);

String deletePartcCategory(Long categoryId);

ModelCategory toupdateCategory(ModelCategory category, Long categoryId);

}
