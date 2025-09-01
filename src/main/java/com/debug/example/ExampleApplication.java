package com.debug.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ExampleApplication {

	public static void main(String[] args) {

		SpringApplication.run(ExampleApplication.class, args);

		final CollectionsDemo demo = new CollectionsDemo();
		demo.createList();
		demo.createMap();
		demo.createSet();

		List<String> listofCity = new ArrayList<>();

		//listofCity = null;

		System.out.println("Fruits list:" + demo.getFruitList());
		System.out.println("Maps list:" + demo.getCountryCapitalMap());
		System.out.println("Unique list:" + demo.getUniqueNumbers());
		System.out.println("Contains Fruit?:" + demo.containsElement(demo.createList(),"Fruit"));
		System.out.println("Contains Apple?:" + demo.containsElement(demo.createList(),"Apple"));
		System.out.println("Contains City?:" + demo.containsElement(listofCity,"New York"));
		System.out.println("Contains Mango?:" + demo.containsElement(demo.createList(),"Mango"));

	}

}
