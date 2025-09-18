package sampleRepo;

import org.testng.Assert;
import org.testng.annotations.Test;


public class HardAssertProgram {

	@Test
	public void strictLevelComparison() {
		String actual="raja";
		String expected="raja";
		Assert.assertEquals(actual, expected);
		System.out.println("strict level passed");
	}
	
	@Test
	public void containsLevelComparison() {
		String actual="rani";
		String expected="maharani";
		Assert.assertTrue(actual.contains(expected));
		System.out.println("contains level passed");
	}
}
