package pl.seleniumdemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class LoggedUserPage extends BasePage {

    @FindBy(xpath = "//h3[@class='RTL']")
    private WebElement heading;

    @FindBy(xpath = "//div[@class='alert alert-danger']//p")
    private List<WebElement> alerts;

    public LoggedUserPage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return getText(heading);
    }

    public List<String> getVisibleAlert() {
        return getVisibleAlerts(alerts);
    }

}
