package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("sea")
public class SeaShipping implements ShippingStrategy {
	
	@Value("${shipping.sea.base}")
	int base;
	@Value("${shipping.sea.perKg}")
	int perKg;

	@Override
	public double calculateCost(double weight) {
		 double cost = base + perKg * weight;
		return cost;
	}

}
