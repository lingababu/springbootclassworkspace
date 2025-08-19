package com.Order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.Order.entity.Order;
import com.Order.repo.OrderRepo;

@Service(value = "OrderService")
public class OrderServiceImpl implements OrderService {

	@Autowired
	OrderRepo orderRepo;

	@Override
	public Order saveOrUpdate(Order order) {

		return orderRepo.save(order);
	}

	@Override
	@Cacheable
	public Order getOrder(Long id) {
		// TODO Auto-generated method stub
		return orderRepo.findById(id).get();
	}

	@Override
	public Iterable<Order> getAllOrders() {
		// TODO Auto-generated method stub
		return orderRepo.findAll();
	}

	@Override
	public void deleteOrder(Long id) {
		// TODO Auto-generated method stub

		orderRepo.deleteById(id);

		System.out.println("Order has been deleted succesfully.");

	}

}
