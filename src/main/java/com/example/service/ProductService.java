package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Product;
import com.example.repository.ProductRepo;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService 
{

    @Autowired
    private ProductRepo rp;
    
    public Product addProduct(Product p)
    {
    	return rp.save(p);
    }
    
    public List<Product> getAllProducts()
    {
    	return rp.findAll();
    }
    public Product getProductById(int id)
    {
    	return rp.findById(id);
    }
    
    public String deleteProducttById(int id)
    {
    	Product p=rp.findById(id);
    	if(p!=null)
    	{
    		rp.delete(p);
    		return "Product deleted";
    		
    	}
    	return "Failed";
    	
    }

	public String update(int id, Product p) 
	{
		Product oldPro=rp.findById(id);
		if(oldPro!=null)
		{
			Product newPro=rp.save(p);
			
			if(newPro!=null)
			{
				return "Updated";
			}
					
		}
		return "No Products";
			
			
		// TODO Auto-generated method stub
		
	}

	public List<Product> getAllProductsById(int categoryId) {
		
		return rp.findByCategoryId(categoryId);
	}

	

	public void deleteProductsByCategoryId(int categoryId) {
		// TODO Auto-generated method stub
		rp.deleteAllByCategoryId(categoryId);
		
	}

	

	
}
