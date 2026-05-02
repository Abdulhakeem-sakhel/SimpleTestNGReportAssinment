package test;

import org.testng.Reporter;
import org.testng.annotations.*;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;
import org.testng.TestNG;
import java.util.List;

public class ReporterCheck {

    @BeforeClass
    public void setUp() {
        Reporter.log("BeforeClass log");
    }

    @Test
    public void testMethod() {
        Reporter.log("Test log");
    }

    @AfterClass
    public void tearDown() {
        Reporter.log("AfterClass log");
    }

    // Run this main to inspect what TestNG actually stores internally
    public static void main(String[] args) {
        TestNG tng = new TestNG();
        tng.setTestClasses(new Class[]{ReporterCheck.class});

        TestListenerAdapter adapter = new TestListenerAdapter();
        tng.addListener(adapter);
        tng.run();

        System.out.println("=== Reporter Output for config methods ===");
        adapter.getPassedConfigurations().forEach(tr -> {
            List<String> output = Reporter.getOutput(tr);
            System.out.println(tr.getMethod().getMethodName() + " => " + output);
        });

        System.out.println("=== Reporter Output for test methods ===");
        adapter.getPassedTests().getAllResults().forEach(tr -> {
            List<String> output = Reporter.getOutput(tr);
            System.out.println(tr.getMethod().getMethodName() + " => " + output);
        });
    }
}
