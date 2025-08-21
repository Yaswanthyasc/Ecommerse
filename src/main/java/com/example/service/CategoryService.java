package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Category;
import com.example.repository.CategoryRepository;

@Service
public class CategoryService 
{
	@Autowired
	CategoryRepository cr;

	public List<Category> getAllCategories() 
	{
		
		return cr.findAll();
	}

	public void deleteCategoryById(int id) {
		cr.deleteById(id);
		// TODO Auto-generated method stub
		
	}

	public Category addCategory(Category category) {
		return cr.save(category);
		// TODO Auto-generated method stub
		
	}

	public Category updateCategory(int id, Category category) 
	{
		Category c=cr.findById(id).get();
		if(c!=null)
		{
			return cr.save(category);
			
		}
		return null;
		// TODO Auto-generated method stub
		
	}
	
	

}
