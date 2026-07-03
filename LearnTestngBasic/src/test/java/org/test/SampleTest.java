package org.test;

import java.io.IOException;
import java.util.Date;

import org.baseec.BaseClasss;
import org.page.SignInTest;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SampleTest extends BaseClasss {
	
	@BeforeClass
	private void beforeClass() {
		System.out.println("This is Before Class");
		browserLaunch();
		urlLaunch("https://www.instagram.com/accounts/emailsignup/?next=");
		maximize();
		implicitlyWait(10);
	}
	
	@AfterClass
	private void afterClass() {
		System.out.println("This is After Class");
		quit();
	}
	
	@BeforeMethod
	private void beforeMethod() {
		System.out.println("Start Time: " + new Date());
	}
	
	@AfterMethod
	private void afterMethod() {
		System.out.println("End Time: " + new Date());
	}
	
	
	@Test
	private void test1() throws IOException {
		System.out.println("This is Test ONE");
//		urlLaunch("https://www.instagram.com/accounts/emailsignup/?next=");
//		maximize();
//		implicitlyWait(10);
		
	    SoftAssert sa = new SoftAssert();
	    sa.assertTrue(currentUrl().contains("/accounts"),"verify url");
	    
	    SignInTest si=new SignInTest();
	    
	    sendKeys(si.getTemail(),"testing123@yahoo.com");
	    sa.assertEquals(getAttribute(si.getTemail()), "testing123@yahoo.com", "Verify Email");
	    
	    sendKeys(si.getTpass(),"Test@123");
	    sa.assertEquals(getAttribute(si.getTpass()), "Test@123", "Verify Password");
		
	    sendKeys(si.getTfull(),"Automation Tester");
	    sa.assertEquals(getAttribute(si.getTfull()), "Automation Tester", "Verify FullName");
	    
	    sendKeys(si.getTuser(),"Test12_User_12");
	    sa.assertEquals(getAttribute(si.getTuser()), "Test12_User_12", "Verify UserName");
	    
	    sa.assertAll();
	    
	    screenShot(driver, "Test1");
	    
//	    refresh();
	}
	
	@Parameters({"email","password","fullname","username"})
	@Test
	private void test2(String email, String pass, String fname, String user) throws IOException {
		
		System.out.println("This is Test TWO");
		
		refresh();
		
//		urlLaunch("https://www.instagram.com/accounts/emailsignup/?next=");
//		maximize();
//		implicitlyWait(10);
		
		SoftAssert sa = new SoftAssert();

		SignInTest si=new SignInTest();
		
		
		sendKeys(si.getTemail(),email);
	    sa.assertEquals(getAttribute(si.getTemail()), "testing1234@yahoo.co.in", "Verify Email");
	    
	    sendKeys(si.getTpass(),pass);
	    sa.assertEquals(getAttribute(si.getTpass()), "Test@1234", "Verify Password");
		
	    sendKeys(si.getTfull(),fname);
	    sa.assertEquals(getAttribute(si.getTfull()), "Selenium Tester", "Verify FullName");
	    
	    sendKeys(si.getTuser(),user);
	    sa.assertEquals(getAttribute(si.getTuser()), "Test_1User1", "Verify UserName");
	    
	    sa.assertAll();
	    
//		si.getTemail().clear();
//		si.getTpass().clear();
	    
	    screenShot(driver, "Test2");
	}
	
	
	@Test(dataProvider="login")
	private void test3(String email, String pass, String fname, String user) throws IOException {
		
		System.out.println("This is Test THREE");
		
		refresh();

		SoftAssert sa = new SoftAssert();

		SignInTest si=new SignInTest();
		
		
		sendKeys(si.getTemail(), email);
		sa.assertEquals(getAttribute(si.getTemail()), email, "Verify Email");
		
		sendKeys(si.getTpass(), pass);
	    sa.assertEquals(getAttribute(si.getTpass()), pass, "Verify Password");
	    
		sendKeys(si.getTfull(), fname);
	    sa.assertEquals(getAttribute(si.getTfull()), fname, "Verify FullName");
	    
		sendKeys(si.getTuser(), user);
	    sa.assertEquals(getAttribute(si.getTuser()), user, "Verify UserName");

		
	    sa.assertAll();
	    
	    screenShot(driver, "Test3");
	}	
	
	@DataProvider(name="login",indices=1)
	private Object [][] idata(){
			Object obj[][]= {{"testing1212@gmail.com","Test@1212","Tester Tester","Tt_12User_12"},
					{"testing1414@gmail.com","Test@1414","Real Tester","Tt14T14UN"}};
			
			return obj;
		}
	
	
}
