package pl.seleniumdemo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HotelSearchPage extends BasePage {

    @FindBy(xpath = "//span[text()='Search by Hotel or City Name']")
    private WebElement searchHotelSpan;

    @FindBy(css = "#select2-drop input")
    private WebElement searchHotelInput;

    @FindBy(xpath = "//span[@class='select2-match']")
    private WebElement hotelMatch;

    @FindBy(name = "checkin")
    private WebElement checkinDate;

    @FindBy(name = "checkout")
    private WebElement checkoutDate;

    @FindBy(id = "travellersInput")
    private WebElement travellersInput;

    @FindBy(id = "adultPlusBtn")
    private WebElement adultPlusBtn;

    @FindBy(id = "childPlusBtn")
    private WebElement childPlusBtn;

    @FindBy(xpath = "//button[text()=' Search']")
    private WebElement searchBtn;

    private static final Logger logger = LogManager.getLogger(HotelSearchPage.class);

    public HotelSearchPage(WebDriver driver) {
        super(driver);
    }

    public HotelSearchPage setCity(String cityName) {
        logger.info("Setting city: {}", cityName);
        searchHotelSpan.click();
        searchHotelInput.sendKeys(cityName);
        click(hotelMatch);
        return this;
    }

    public HotelSearchPage setDates(String checkin, String checkout) {
        logger.info("Setting dates check-in {}  check-out: {}", checkin, checkout);
        checkinDate.sendKeys(checkin);
        checkoutDate.sendKeys(checkout);
        return this;
    }

    public HotelSearchPage setTravellers(int adultsToAdd, int childToAdd) {
        logger.info("Adding adults: {} and children: {}", adultsToAdd, childToAdd);
        travellersInput.click();
        addTraveler(adultPlusBtn, adultsToAdd);
        addTraveler(childPlusBtn, childToAdd);
        return this;
    }

    private void addTraveler(WebElement travelerBtn, int numberOfTravelers) {
        for (int i = 0; i < numberOfTravelers; i++) {
            click(travelerBtn);
        }
    }

    public ResultsPage performSearch() {
        logger.info("Performing search");
        searchBtn.click();
        return new ResultsPage(driver);
    }
}
