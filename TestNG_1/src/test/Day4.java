package test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day4 {

    /**
     * Web login test for Home Loan with parameter injection.
     * This will take the "URL" parameter from testng.xml.
     */
    @Parameters({"URL"})
    @Test
    public void webLoginHomeLoan_WithParam(String url) {
        System.out.println("Day4 : WebLoginHomeLoan with Parameter");
        System.out.println("URL: " + url);
    }

    /**
     * Simple Web login test for Home Loan.
     */
    @Test
    public void webLoginHomeLoan() {
        System.out.println("Day4 : WebLogin_HomeLoan");
    }

    /**
     * Grouped test example — part of the "Smoke" group.
     */
    @Test(groups = {"Smoke"})
    public void mobileLoginHomeLoan_Smoke() {
        System.out.println("Day4 : MobileLoginHomeLoan @Test(groups={\"Smoke\"})");
    }

    /**
     * API login test for Home Loan.
     */
    @Test
    public void loginAPIHomeLoan() {
        System.out.println("Day4 : Login_API_HomeLoan");
    }
}
