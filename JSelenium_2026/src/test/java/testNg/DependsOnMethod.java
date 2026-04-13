package testNg;

import org.testng.annotations.Test;

public class DependsOnMethod {
	
	    @Test (priority = 1)
		public void signUp() {
			System.out.println("signUp");
		}
	    
	    @Test (dependsOnMethods = "signUp")
	  	public void logIn() {
	  		System.out.println("logIn");
	  	}
	    
	    @Test ( priority  = 3,description = "Manual Exception Triggered Here")
	  	public void searchProduct() {
	  		System.out.println("searchProduct");
	  		throw new RuntimeException();
	  	}
	    
	    @Test (dependsOnMethods = "testNg.DependsOnMethod.searchProduct", alwaysRun = true)
	  	public void addToCart() {
	  		System.out.println("addToCart");
	  	}
	    
	    @Test (enabled = false)
	  	public void signOut() {
	  		System.out.println("signOut");
	  	}
}
