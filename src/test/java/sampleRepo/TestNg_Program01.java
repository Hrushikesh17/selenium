package sampleRepo;

import org.testng.annotations.Test;

// @test = it is used instead of main method .
// it is a class level and method level annotation 
public class TestNg_Program01 {
	@Test(priority=1)
	public void createUser() {
		System.out.println("created");
	}

	@Test(priority=2)
	public void modifyUser() {
		System.out.println("modified");
	}
	@Test(priority=3)
	public void deleteUser() {
		System.out.println("deleted");
	}
}
