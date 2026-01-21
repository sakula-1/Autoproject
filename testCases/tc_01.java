package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.Baseclass;

public class tc_01 extends Baseclass {
@Test
(priority=1,groups= {"sanity"})
public void register()
{
	logger.info("starting of Homepage");
	HomePage hp = new HomePage(driver);
	hp.clickRegister();
	logger.info("starting of Registerpage");
	RegisterPage rp=new RegisterPage(driver);
    rp.firstName("rahul1");
    rp.lastName("jjone1");
    rp.addressName("saket delhi");
    rp.cityName("new delhi");
    rp.stateName("delhi");
    rp.zipcodeNum("110016");
    rp.phoneNum("1234567890");
    rp.ssnName("123");
    rp.usernameName("rahima");
    rp.custPass("rahi@123");
    rp.confPass("rahi@123");
    rp.clickRegister();
    String    expectedtitle="ParaBank | Customer Created";
    String    actualtitle=driver.getTitle();
     Assert.assertEquals(expectedtitle, actualtitle);
    logger.info("ending of Homepage");
}
}
