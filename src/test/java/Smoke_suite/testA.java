package Smoke_suite;

import org.testng.annotations.Test;

public class testA {
	@Test(groups="smoke")
	public void TestA() {
		System.out.println("in test A");
	}
	@Test(groups="smoke")
	public void TestAA() {
		System.out.println("in test AA");
	}

}
