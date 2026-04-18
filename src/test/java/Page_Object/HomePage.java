package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Buypage{
    WebDriver driver;
    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath="//div[@id='inPageSearchForm_0']")
    WebElement buyoptn;

    @FindBy(xpath = "//div[@id='inPageSearchForm_1']" )
    WebElement rentoptn;

    @FindBy(xpath="//div[@id='d_landmark_inPageSearchBox']")
    WebElement  searchbar;






    public void clickBuyoptn(){
        buyoptn.click();

    }

    public void clickRentoptn(){
        rentoptn.click();
    }

    public void Loction(String Location){
        searchbar.sendKeys(Location);
    }

}
