package com.demo.dao;

import java.util.ArrayList;

import com.demo.beans.Product;

public class ProductDaoImpl implements ProductDao{
	
	 ArrayList<Product> products = new ArrayList<>();
	
	public ProductDaoImpl() {
		products.add(new Product(101, 23000, "level 1"));
		products.add(new Product(102, 8000, "level 1"));
		products.add(new Product(103, 900, "level 1"));
		products.add(new Product(104, 50, "level 1"));
		products.add(new Product(105, 499, "level 1"));
		products.add(new Product(106, 99, "level 1"));
	}
	
	
	public Product getProductById(int pid) {
		for(Product p:products) {
			if(p.getPid()==pid) {
				return p;
			}
		}
		return null;
	}
	@Override
	public ArrayList<Product> getProductList() {
		return products;
	}

}
