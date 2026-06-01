package com.nit.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.nit.sbean")
@PropertySource("com/nit/properties/Shipping.properties")
public class AppConfig {
	
	
	
	

}
