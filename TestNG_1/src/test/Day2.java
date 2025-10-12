package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Day2 {

    /**
     * Runs once before any @Test method inside this <test> tag in testng.xml.
     */
    @BeforeTest
    public void prerequisite() {
        System.out.println("Day2 : I will execute first @BeforeTest");
    }

    /**
     * A test method that belongs to the "Smoke" group.
     * This allows selective execution of test cases by group name.
     */
    @Test(groups = {"Smoke"})
    public void groups() {
        System.out.println("Day2 : Good @Test(groups={\"Smoke\"})");
    }

    /**
     * Another simple test method for demonstration.
     */
    @Test
    public void demo() {
        System.out.println("Day2 : Good Morning Again!!!");
    }

    /**
     * Runs once after all @Test methods inside this <test> tag are completed.
     */
    @AfterTest
    public void lastExecution() {
        System.out.println("Day2 : I will execute last @AfterTest");
    }
}
