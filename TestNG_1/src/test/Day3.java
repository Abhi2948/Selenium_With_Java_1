package test;

import org.testng.annotations.*;

public class Day3 {

    /**
     * Runs before the entire test suite starts.
     */
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Day3 : I am no.1 @BeforeSuite");
    }

    /**
     * Runs once before any test method in this class is executed.
     */
    @BeforeClass
    public void beforeClass() {
        System.out.println("Day3 : Before executing any method in the class @BeforeClass");
    }

    /**
     * Runs before every individual @Test method in this class.
     */
    @BeforeMethod
    public void beforeEveryTest() {
        System.out.println("Day3 : I will execute before every test method in Day3 class @BeforeMethod");
    }

    /**
     * Runs after every individual @Test method in this class.
     */
    @AfterMethod
    public void afterEveryTest() {
        System.out.println("Day3 : I will execute after every test method in Day3 class @AfterMethod");
    }

    /**
     * Runs once after all test methods in this class are executed.
     */
    @AfterClass
    public void afterClass() {
        System.out.println("Day3 : After executing any method in the class @AfterClass");
    }

    /**
     * Example test with @Parameters (often asked in interviews).
     */
    @Parameters({"URL", "APIKey/username"})
    @Test
    public void webLoginCarLoanWithParams(String urlName, String key) {
        System.out.println("Day3 : WebLoginCarLoan @Parameters({\"URL\",\"APIKey/username\"})");
        System.out.println(urlName);
        System.out.println(key);
    }

    /**
     * Simple Web login test for Car Loan.
     */
    @Test
    public void webLoginCarLoan() {
        System.out.println("Day3 : WebLogin_Carloan");
    }

    /**
     * Grouped test example — part of the "Smoke" test group.
     */
    @Test(groups = {"Smoke"})
    public void mobileLoginCarLoan_Smoke() {
        System.out.println("Day3 : MobileLogincarLoan @Test(groups={\"Smoke\"})");
    }

    /**
     * Simple Mobile login test for Car Loan.
     */
    @Test
    public void mobileLoginCarLoan() {
        System.out.println("Day3 : MobileLogin_CarLoan");
    }

    /**
     * Disabled test example (will be skipped during execution).
     * Common interview question.
     */
    @Test(enabled = false)
    public void mobileSigninCarLoan_Disabled() {
        System.out.println("Day3 : Mobile_signin @Test(enabled=false)");
    }

    /**
     * Test with @DataProvider to pass multiple sets of login credentials.
     */
    @Test(dataProvider = "getData")
    public void mobileSignoutCarLoan(String username, String password) {
        System.out.println("Day3 : Mobile_signout");
        System.out.println(username);
        System.out.println(password);
    }

    /**
     * Test with a timeout — fails if execution takes longer than 4 seconds.
     */
    @Test(timeOut = 4000)
    public void mobileSignoutCarLoan_Timeout() {
        System.out.println("Day3 : Mobile_signout @Test(timeOut=4000)");
    }

    /**
     * Test that depends on successful execution of webLoginCarLoan().
     */
    @Test(dependsOnMethods = "webLoginCarLoan")
    public void apiCarLoan() {
        System.out.println("Day3 : API_login_carloan @Test(dependsOnMethods=\"webLoginCarLoan\")");
    }

    /**
     * Another API login example.
     */
    @Test
    public void loginAPICarLoan() {
        System.out.println("Day3 : Login_API_CarLoan");
    }

    /**
     * Provides test data for mobileSignoutCarLoan().
     * Commonly asked in interviews.
     */
    @DataProvider
    public Object[][] getData() {
        Object[][] data = new Object[3][2];

        data[0][0] = "firstsetusername";
        data[0][1] = "firstpassword";

        data[1][0] = "secondsetusername";
        data[1][1] = "secondpassword";

        data[2][0] = "thirdsetusername";
        data[2][1] = "thirdpassword";

        return data;
    }
}
