package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("air")
public class AirShipping implements ShippingStrategy {

	@Value("${shipping.air.base}")
	int base;
	@Value("${shipping.air.perKg}")
	int perKg;

	@Override
	public double calculateCost(double weight) {
		double cost = base + perKg * weight;
		return cost;
	}

}
