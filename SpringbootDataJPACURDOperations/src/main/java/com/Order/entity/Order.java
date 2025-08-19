package com.Order.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "orders")
public class Order {

	@Id
	@Column(name = "order_id")
	private Long orderId;

	@Column(name = "customer_id")
	private Long customerId;

	@Column(name = "date_purchased")
	private LocalDate datePurchased;
	
	@Enumerated(value =EnumType.STRING)
	@Column(name = "status")
	private orderStatus orderStatus;

}
