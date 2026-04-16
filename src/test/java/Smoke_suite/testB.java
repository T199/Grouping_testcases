package Smoke_suite;

import org.testng.annotations.Test;

public class testB {
	@Test(groups="smoke")
	public void TestB() {
		System.out.println("in test B");
	}
	@Test(groups={"smoke","sanity"})
	public void TestBB() {
		System.out.println("in test BB");
	}
}
