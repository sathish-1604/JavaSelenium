package testNg;

import org.testng.annotations.Test;

public class Groups {
    @Test(groups = {"smoke"})
	public void signUp() {
		System.out.println("SignUp");
	}
    @Test(groups = {"reg"})
    public void logIn() {
    	System.out.println("logIn");
    }
    @Test(groups = {"sanity"})
    public void searchProduct() {
    	System.out.println("searchProduct");
    }
    @Test(groups = {"sanity"})
    public void addToCart() {
    	System.out.println("addToCart");
    }
    @Test(groups = {"smoke","reg"})
    public void signOut() {
    	System.out.println("signOut");
    }

}
