package com.pluralsight.NorthwindTradersSpringBoot;

import com.pluralsight.NorthwindTradersSpringBoot.models.Product;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.*;
import java.util.List;

@SpringBootApplication
public class NorthwindTradersSpringBootApplication {

	private static ProductDao productDao = new SimpleProductDao();

	public static void main(String[] args) {
		SpringApplication.run(NorthwindTradersSpringBootApplication.class, args);



		String prompt = """
				PLease make a choice:
				1. List Products
				2. Add Product
				Choose A Number
				""";

		while(true){
			int choice = ConsoleHelper.promptForInt(prompt);
			switch (choice){
				case 1: 
					doListProducts();
					break;
				case 2: 
					doAddProduct();
					break;
				case 0:
					return;
				default:
					System.out.println("Error");
			}
		}

	}

	private static void doAddProduct() {
		String productName = ConsoleHelper.promptForString("Enter a name for the product: ");
		String productCategory = ConsoleHelper.promptForString("Enter category");
		double productPrice = ConsoleHelper.promptForDouble(" enter price");
		Product product = new Product(0,productName,productCategory, productPrice);
		productDao.add(product);

	}

	private static void doListProducts() {
		List<Product> products = productDao.getAll();
		for (Product p : products){
			System.out.println(p);
		}


	}

}
