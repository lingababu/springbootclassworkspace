package com.pack.Model;

public class Plan {
	
	private String planId;
	private String description;
	private double amount;
	private String validate;
	
	public Plan(String planId, String description, double amount, String validate) {
		this.planId = planId;
		this.description = description;
		this.amount = amount;
		this.validate = validate;
	}
	
	public String getPlanId() {
		return planId;
	}
	public void setPlanId(String planId) {
		this.planId = planId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getValidate() {
		return validate;
	}
	public void setValidate(String validate) {
		this.validate = validate;
	}
	
	@Override
	public String toString() {
		return "Plan [planId= " + planId + ", description= " + description + ", amount= " + amount + ", validate= "
				+ validate + "]";
	}
}
