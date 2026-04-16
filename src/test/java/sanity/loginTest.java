package sanity;

import org.testng.annotations.Test;

public class loginTest {
	@Test(groups = {"smoke", "login"})
	public void testValidLogin() {
	    // test steps
		System.out.println("in testValidLogin");
	}

	@Test(groups = {"regression", "checkout"})
	public void testCheckoutFlow() {
		System.out.println("in testCheckoutFlow test");
	    // test steps
	}

}
