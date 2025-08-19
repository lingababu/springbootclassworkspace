package com.Order.runner;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.Order.entity.Order;
import com.Order.entity.orderStatus;
import com.Order.service.OrderService;

@Component
public class OrderRunner implements ApplicationRunner {

	@Autowired
	OrderService orderService;

	@Override
	public void run(ApplicationArguments args) throws Exception {

		Order order1 = new Order(1001L, 1L, LocalDate.of(2025, 03, 28), orderStatus.ORDERED);
		Order order2 = new Order(1002L, 2L, LocalDate.of(2025, 03, 8), orderStatus.DELIVERED);
		Order order3 = new Order(1003L, 3L, LocalDate.of(2025, 03, 12), orderStatus.CANCELED);
		Order order4 = new Order(1004L, 1L, LocalDate.of(2025, 03, 16), orderStatus.REFUNDED);
		Order order5 = new Order(1005L, 2L, LocalDate.of(2025, 03, 28), orderStatus.CANCELED);
		Order order6 = new Order(1006L, 2L, LocalDate.of(2025, 03, 28), orderStatus.CANCELED);
		Order order7 = new Order(1006L, 2L, LocalDate.of(2025, 03, 28), orderStatus.CANCELED);

		orderService.saveOrUpdate(order1);
		orderService.saveOrUpdate(order2);
		orderService.saveOrUpdate(order3);
		orderService.saveOrUpdate(order4);
		orderService.saveOrUpdate(order5);
		orderService.saveOrUpdate(order6);
		orderService.saveOrUpdate(order7);


		System.out.println("-".repeat(30));

		Order order = orderService.getOrder(1003L);

		System.out.println(order);

		System.out.println("-".repeat(30));

		Iterable<Order> iterable = orderService.getAllOrders();

		iterable.forEach(System.out::println);

		System.out.println("-".repeat(30));

		orderService.deleteOrder(1005L);

	}

}
