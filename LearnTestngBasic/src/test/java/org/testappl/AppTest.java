package org.testappl;

import java.util.Date;

import org.baseec.BaseClasss;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.page.SignInTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppTest extends BaseClasss {
	
	@BeforeClass
	public static void beforeClass() {
		browserLaunch();
		urlLaunch("https://www.instagram.com/accounts/emailsignup/?next=");
		maximize();
		implicitlyWait(10);
	}
	
	@Before
	public void before() {
		Date dt1=new Date();
		System.out.println("Start Time: " + dt1);
	}
	
	@After
	public void after() {
		Date dt1=new Date();
		System.out.println("End Time: " + dt1);
	}
	
	
	@AfterClass
	public static void afterClass() {
		//quit();
	}

	@Test
	public void test() {
		Assert.assertTrue(currentUrl().contains("accounts"));
		
		SignInTest si = new SignInTest();
		
		sendKeys(si.getTemail(), "testing@gmail.com");
		Assert.assertEquals("testing@gmail.com", getAttribute(si.getTemail()));
	
		sendKeys(si.getTpass(), "test@123");
		Assert.assertEquals("test@123", getAttribute(si.getTpass()));
		
		sendKeys(si.getTuser(), "automation tester");
		Assert.assertEquals("automation tester", getAttribute(si.getTuser()));
		
		sendKeys(si.getTfull(),"Software Tester");
		Assert.assertEquals("Software Tester", getAttribute(si.getTfull()));
	
//		moveToElement(si.gettMonth());
//	    selectByIndex(si.gettMonth(), 5);
//	    selectByValue(si.gettDay(), "17");
//	    selectByVisibleText(si.gettYear(), "2026");
	}

}
