package com.Order.service;

import com.Order.entity.Order;

public interface OrderService {

	Order saveOrUpdate(Order order);

	Order getOrder(Long id);

	Iterable<Order> getAllOrders();

	void deleteOrder(Long id);
}
