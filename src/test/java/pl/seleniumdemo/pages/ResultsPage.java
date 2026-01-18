package pl.seleniumdemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.Objects;

public class ResultsPage extends BasePage {

    @FindBy(xpath = "//h4[contains(@class, 'list_title')]//b")
    private List<WebElement> hotelList;

    @FindBy(css = ".itemscontainer h2")
    private WebElement noResultHeading;

    public ResultsPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getHotelName() {
        waitForListToAppear(hotelList);
        return hotelList.stream()
                .map(el -> Objects.requireNonNull(el.getAttribute("textContent")).trim()) // trim() usuwa zbędne spacje z nazw
                .toList();
    }

    public String getnoResultHeading() {
        return getText(noResultHeading);
    }
}
