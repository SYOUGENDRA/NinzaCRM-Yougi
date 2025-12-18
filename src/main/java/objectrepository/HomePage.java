package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText="Campaigns")
	private WebElement campaign;



	@FindBy(linkText="Products")
	private WebElement product;

	@FindBy(xpath="//span[text()='Create Campaign']")
	private WebElement createCampBtn;

	@FindBy(xpath="(//div[contains(@class,'user-icon')])[2]")
	private WebElement Usericon;


	@FindBy(xpath="//div[@class='dropdown-item logout']")
	private WebElement LogoutBtn;




	public WebElement getCampaign() {
		return campaign;
	}


	public WebElement getProduct() {
		return product;
	}


	public WebElement getCreateCampBtn() {
		return createCampBtn;
	}


	public WebElement getUsericon() {
		return Usericon;

	}
	public WebElement getLogoutBtn() {
		return LogoutBtn;
	}
}
