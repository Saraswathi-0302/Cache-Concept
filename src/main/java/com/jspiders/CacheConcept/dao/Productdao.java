package com.jspiders.CacheConcept.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jspiders.CacheConcept.dto.Product;

public class Productdao {
	public static void insertProduct(int pid,String pName,double price,String discount,int quantity)
	{

		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();


		Product pro=new Product();

		pro.setPid(pid);
		pro.setpName(pName);
		pro.setPrice(price);
		pro.setDiscount(discount);
		pro.setQuantity(quantity);


		transaction.begin();
		manager.persist(pro);
		transaction.commit();
		
		System.out.println("Successfully Inserted!!!");
	}
	public static void findProduct(int pid) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");

		EntityManager manager = factory.createEntityManager();

		Product product = manager.find(Product.class, pid);

		System.out.println(product);
		System.out.println(product.getPid());
		System.out.println(product.getpName());
		System.out.println(product.getPrice());
		System.out.println(product.getDiscount());
		System.out.println(product.getQuantity());
	}

}