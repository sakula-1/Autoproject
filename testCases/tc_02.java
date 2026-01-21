package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Myaccountspage;
import testBase.Baseclass;

public class tc_02 extends Baseclass {
@Test(priority=1,groups= {"regression"})
public void login()
{
	try {
        // Step 1: Enter username & password
        HomePage hpl = new HomePage(driver);
        logger.info("Entering username and password...");
        hpl.setUsername(p.getProperty("username"));
        hpl.setPassword(p.getProperty("password"));
        hpl.clicklogin();
        // Step 2: Verify My Account Page is displayed
        Myaccountspage macc = new Myaccountspage(driver);
         boolean targetPage = macc.isMyaccountPageexist();
        Assert.assertTrue(targetPage, "Welcome sam peter");
        logger.info("Login test case passed!");
    } catch (Exception e) {
        logger.error("Login test case failed due to exception: " + e.getMessage());
        Assert.fail("Test case failed due to exception: " + e.getMessage());
    }

    logger.info("Finished the login test case.");
	      
	      
	     
}

}