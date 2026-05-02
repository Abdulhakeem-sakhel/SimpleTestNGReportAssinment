package report.test;

import static org.testng.Assert.assertEquals;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoB {
	
	@Test
	public void isTrue() {
		Reporter.log("Running test isTrue from DemoB");
		assertEquals(true, true);
	}
	
	@Test
	public void isFalse() {
		Reporter.log("Running test isFalse from DemoB");
		assertEquals(false, false);
	}
	
}

