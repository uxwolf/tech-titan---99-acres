package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Buypage {

    WebDriver driver;

    public Buypage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    //test

}
