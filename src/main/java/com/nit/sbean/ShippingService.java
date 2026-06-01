package com.nit.sbean;

import java.util.Map;

import org.springframework.stereotype.Component;

@Component("shippingService")
public class ShippingService {

	

	Map<String, ShippingStrategy> map;

	public ShippingService(Map<String, ShippingStrategy> map) {
		this.map = map;
	}

	public double getShippingCost(String type, double weight) {
		
		ShippingStrategy shippingStrategy = map.get(type);
		return shippingStrategy.calculateCost(weight);
	}

}
