package com.jspiders.CacheConcept;

import com.jspiders.CacheConcept.dao.Productdao;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       // System.out.println( "Hello World!" );
    	
    	//This Is For Insert
    	
    	//Productdao.insertProduct(101, "Smart Phone", 15999.99, "15%", 10);
    	//Productdao.insertProduct(102, "Dell", 40000.99, "20%", 25);
    	//Productdao.insertProduct(103, "Smart Watch", 60000.99, "10%", 15);
    	
    	
    	//This Is For Find
    	
    	Productdao.findProduct(101);
    	
    	
    }
}
