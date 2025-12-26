package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class InventoryPage extends BasePage{

    WebDriver driver;

    public InventoryPage (WebDriver driver){
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".inventory_list")
    List<WebElement> inventoryList;

    public void checkPriceForGivenElement(int elementIndex, String expectedPrice) {
        Assert.assertEquals(inventoryList.get(elementIndex).findElement(By.cssSelector(".inventory_item_price")).getText(), expectedPrice);
    }
}
