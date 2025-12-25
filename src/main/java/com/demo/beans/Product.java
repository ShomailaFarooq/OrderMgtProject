package com.demo.beans;

public class Product {
	
	private int pid;;
	private double pprice;
	private String category;
	
	public Product() {}
	
	
	public Product(int pid, double pprice, String category) {
		super();
		this.pid = pid;
		this.pprice = pprice;
		this.category = category;
		
	}


	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public double getPprice() {
		return pprice;
	}

	public void setPprice(double pprice) {
		this.pprice = pprice;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	
}