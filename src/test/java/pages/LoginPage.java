package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage extends BasePage{
    WebDriver driver;

    public LoginPage (WebDriver driver){
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".login_logo")
    WebElement loginPageTitle;

    @FindBy(css = "#user-name")
    WebElement userName;

    @FindBy(css = "#password")
    WebElement password;

    @FindBy(xpath = "//*[@id='login-button']")
    WebElement submitButton;

    public void checkTitle(String expectedTitle){
        Assert.assertEquals(loginPageTitle.getText(), expectedTitle);
    }

    public void fillUsername(String username){
        userName.sendKeys(username);
    }

    public void fillPassword(String pass){
        password.sendKeys(pass);
    }

    public void clickSubmitButton(){
//        driver.findElement(By.xpath("//*[@id='login-button']")).click(); RADI ISTU STVAR KAO I KOMANDA IZ REDA ISPOD!!!
        submitButton.click();
    }
}
