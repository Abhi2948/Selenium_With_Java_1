package test;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Day1 {

    /**
     * Runs once after all @Test methods in the <test> tag of testng.xml are executed.
     */
    @AfterTest
    public void lastExecution() {
        System.out.println("Day1 : I will execute last @AfterTest");
    }

    /**
     * First test case — can be used to verify basic functionality.
     * (You can uncomment the Assert to force this test to fail intentionally.)
     */
    @Test
    public void demo() {
        System.out.println("Day1 : Hello Abhishek");
//         Uncomment to test failure:
         Assert.assertTrue(false, "Intentionally failing this test");
    }

    /**
     * Runs once after the entire test suite has finished executing.
     */
    @AfterSuite
    public void afterSuite() {
        System.out.println("Day1 : I am the no. 1 at last @AfterSuite");
    }

    /**
     * Second test case — a simple demonstration.
     */
    @Test
    public void secondTest() {
        System.out.println("Day1 : Good bye");
    }
}
