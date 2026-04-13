package testNg;

import org.testng.annotations.Test;

public class Priority {
    @Test (priority = -1)
	public void signUp() {
		System.out.println("signUp");
	}
    
    @Test (priority = 0)
  	public void logIn() {
  		System.out.println("logIn");
  	}
    
    @Test (priority = 3)
  	public void searchProduct() {
  		System.out.println("searchProduct");
  	}
    
    @Test (priority = 4)
  	public void addToCart() {
  		System.out.println("addToCart");
  	}
    
    @Test (priority = 5)
  	public void signOut() {
  		System.out.println("signOut");
  	}
    

}
