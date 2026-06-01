package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("road")
public class RoadShipping implements ShippingStrategy {
	@Value("${shipping.road.base}")
	int base;
	@Value("${shipping.road.perKg}")
	int perKg;


	@Override
	public double calculateCost(double weight) {
		 double cost = base + perKg * weight;
		return cost;
	}

}
