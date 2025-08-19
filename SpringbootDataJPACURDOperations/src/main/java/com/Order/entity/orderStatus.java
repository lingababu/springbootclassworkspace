package com.Order.entity;

public enum orderStatus {

	ORDERED("ordered"), PROCESSED("processed"), DELIVERED("delivered"), REFUNDED("refunded"), CANCELED("canceled"),;

	private String value;

	private orderStatus(String value) {
		this.value = value;
	}

	public String getValue() {

		return value;
	}

}
