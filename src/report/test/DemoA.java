package report.test;

import static org.testng.Assert.assertEquals;

import org.testng.Reporter;
import org.testng.annotations.Test;


public class DemoA {
	@Test
	public void isTrue() {
		Reporter.log("Running test isTrue from DemoA");
		assertEquals(true, true);
	}
	
	@Test
	public void isFalse() {
		Reporter.log("Running test isFalse from DemoA");
		assertEquals(false, false);
	}
	
}
