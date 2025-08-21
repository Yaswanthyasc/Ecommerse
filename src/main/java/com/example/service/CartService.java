package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.model.Cart;
import com.example.model.Userr;
import com.example.repository.CartRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {
	@Autowired
	CartRepository cr;
	
	public Cart addCart(Cart c)
	{
		return cr.save(c);
		
	}

	

	public Cart getCartDetailsByUserIdAndProductId(int id, int productId) 
	{
		return cr.findAllByUserIdAndProductId(id,productId);
	}



	public List<Cart> getAllCartItemsByUserrId(int id) {
		// TODO Auto-generated method stub
		return cr.findAllByUserId(id);
		
	}



	public boolean deleteCartItem(int cartId) 
	{
		Cart c=cr.findById(cartId).get();
		if(c!=null)
		{
			cr.delete(c);
			return true;
			
		}
		return false;
	}



	public List<Cart> getCartItems(int  id) {
		// TODO Auto-generated method stub
		return cr.findAllByUserId(id);
	}



@Transactional
	public String deleteAllCartItemsUsingUserrId(int id) {
		// TODO Auto-generated method stub
		System.out.println(cr.deleteAllByUserId(id));
		return "DELETED SUCCESSFULLY";
		
	}



    


	
	
	

}
