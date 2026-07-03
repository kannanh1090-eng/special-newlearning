package org.page;

import org.baseec.BaseClasss;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignInTest extends BaseClasss {
	
	public SignInTest() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//input[@type='text']")
	private WebElement temail;
	
	@FindBy(xpath="//input[@type='password']")
	private WebElement tpass;
	
	@FindBy(xpath="(//input[@inputmode='text'])[3]")
	private WebElement tfull;
	
	@FindBy(xpath="//input[@role='combobox']")
	private WebElement tuser;
	
	@FindBy(xpath="//select[@title='Month:']")
	private WebElement tMonth;
	
	@FindBy(xpath="//select[@title='Day:']")
	private WebElement tDay;
	
	@FindBy(xpath="//select[@title='Year:']")
	private WebElement tYear;

	public WebElement getTemail() {
		return temail;
	}

	public WebElement getTpass() {
		return tpass;
	}

	public WebElement getTuser() {
		return tuser;
	}

	public WebElement gettMonth() {
		return tMonth;
	}

	public WebElement gettDay() {
		return tDay;
	}

	public WebElement gettYear() {
		return tYear;
	}

	public WebElement getTfull() {
		return tfull;
	}

}
