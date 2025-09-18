package sampleRepo;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class TestNg_Program2 {
	
//	@Ignore
	@Test(priority=1, invocationCount = 10)
	public void createUser() {
		System.out.println("created");
	}

	@Test(priority=2, /*enabled=false*/ invocationCount = 1, dependsOnMethods = {"createUser"})
	public void modifyUser() {
		System.out.println("modified");
	}
	@Test(priority=3)
	public void deleteUser() {
		System.out.println("deleted");
	}
}
