package org.baseec;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
//import java.util.Scanner;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClasss {
	
public static WebDriver driver;

public static Actions actions;
	
	public static void browserLaunch() {
		WebDriverManager.chromedriver().setup();
	    driver=new ChromeDriver();
	}

	public static void urlLaunch(String url) {
	    driver.get(url);
	}
	
	public static String currentUrl() {
		String currentUrl=driver.getCurrentUrl();
		return currentUrl;
	}
	
	public static void maximize() {
		driver.manage().window().maximize();
	}
	
	public static void implicitlyWait(long secs) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secs));
	}
	
	public static void sendKeys(WebElement wbe1, String value) {
		wbe1.sendKeys(value);
	}
	
	public void click() {
		click();
	}
	
	public static void quit() {
		driver.quit();
	}
	
	public void refresh() {
		driver.navigate().refresh();
	}
	
	public static String getText(WebElement wbe1) {
		String txt=wbe1.getText();
		return txt;
	}
	
	public static String getAttribute(WebElement wbe1) {
		String txt=wbe1.getAttribute("value");
		return txt;
	}

	public static void moveToElement(WebElement wbe1) {
		Actions ac=new Actions(driver);
		ac.moveToElement(wbe1);
	}
	
	public static void dragAndDrop(WebElement src, WebElement des) {
		Actions ac=new Actions(driver);
		ac.dragAndDrop(src, des);
	}
	
	public static void contextClick(WebElement wbe1) {
		Actions ac=new Actions(driver);
		ac.contextClick(wbe1);
	}
	
	public static void doubleClick(WebElement wbe1) {
		Actions ac=new Actions(driver);
		ac.doubleClick(wbe1);
	}
	
	public static void selectByIndex(WebElement dd, int i) {
		Select ss=new Select(dd);
		ss.selectByIndex(i);
	}
	
	public static void selectByVisibleText(WebElement dd, String value) {
		Select ss=new Select(dd);
		ss.selectByVisibleText(value);
	}
	
	public static void selectByValue(WebElement dd, String val) {
		Select ss=new Select(dd);
		ss.selectByValue(val);
	}
	
//	public static String fileName() {
//	    Scanner sc = new Scanner(System.in);
//	    System.out.println("Enter screenshot name:");
//	    String filename = sc.nextLine();
//	    sc.close();
//	    return filename;

////	   return "C:\\Users\\Kannan\\eclipse-workspace\\LearnAnnAsserts\\Screenshot\\"
////	          + filename + ".png";
//	}

	public static void screenShot(WebDriver driver, String testName) throws IOException {

	    String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

	    String path = "C:\\Users\\Kannan\\eclipse-space\\LearnTestngBasic\\Screenshot\\"
	            + testName + "_" + time + ".png";

	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File src = ts.getScreenshotAs(OutputType.FILE);
	    FileUtils.copyFile(src, new File(path));
	}

}
