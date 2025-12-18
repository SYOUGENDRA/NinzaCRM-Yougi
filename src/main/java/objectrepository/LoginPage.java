package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
       WebDriver driver;
	public LoginPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="username")
	private WebElement UsernameTF;
	
	@FindBy(id="inputPassword")
	private WebElement PwdTF;
	
	@FindBy(xpath="//button[text()='Sign In']")
	private WebElement LoginBtn;
	

	public WebElement getUsernameTF() {
		return UsernameTF;
	}

	public WebElement getLoginBtn() {
		return LoginBtn;
	}

	public WebElement getPwdTF() {
		return PwdTF;
	}
	
			
			
}
