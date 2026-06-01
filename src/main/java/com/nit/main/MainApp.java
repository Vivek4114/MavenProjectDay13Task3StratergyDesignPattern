package com.nit.main;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.ShippingService;

public class MainApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		ShippingService service = ctx.getBean("shippingService", ShippingService.class);
		int choice = 0;
		do {
			System.out.println("Enter 1 for the Air : ");
			System.out.println("Enter 2 for the Sea : ");
			System.out.println("Enter 3 for the road : ");

			System.out.print("Enter the Choice Here : \t ");
			choice = sc.nextInt();
			double weight = 0;
			switch (choice) {
			case 1:
				System.out.println("Enter the Weight of the Shipping : ");
				weight = sc.nextDouble();
				System.out.println("Total Air  Shipping Cost is : " + service.getShippingCost("air", weight));
				break;
			case 2:
				System.out.println("Enter the Weight for Sea the Shipping : ");
				weight = sc.nextDouble();
				System.out.println("Total Sea  Shipping Cost is : " + service.getShippingCost("sea", weight));
				break;
			case 3:
				System.out.println("Enter the Weight fir the road  Shipping : ");
				weight = sc.nextDouble();
				System.out.println("Total Air  Shipping Cost is : " + service.getShippingCost("road", weight));
				break;

			default:
				System.out.println("invalid Choice Please Enter some valid choice");
			}
		} while (choice != 4);

	}
}
