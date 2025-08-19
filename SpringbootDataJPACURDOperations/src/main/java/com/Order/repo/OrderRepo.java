package com.Order.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.Order.entity.Order;


@Repository
public interface OrderRepo extends CrudRepository<Order, Long> {

}
