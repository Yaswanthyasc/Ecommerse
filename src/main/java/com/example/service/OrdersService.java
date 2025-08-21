package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Orders;
import com.example.repository.OrdersRepository;

@Service
public class OrdersService {
	
	@Autowired
	OrdersRepository ordersRepository;

	public Orders addOrder(Orders orders) {
		return ordersRepository.save(orders);
		// TODO Auto-generated method stub
		
	}

	public List<Orders> getAllOrders() {
		// TODO Auto-generated method stub
		return ordersRepository.findAll();
	}

	

	public List<Orders> getOrdersByUserId(int userId) {
		// TODO Auto-generated method stub
		return ordersRepository.findAllByUserId(userId);
	}

}
