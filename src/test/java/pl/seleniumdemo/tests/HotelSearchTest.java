package pl.seleniumdemo.tests;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pl.seleniumdemo.pages.BasePage;
import pl.seleniumdemo.pages.HotelSearchPage;
import pl.seleniumdemo.utils.DateUtils;
import pl.seleniumdemo.utils.ExcelReader;

import java.io.IOException;
import java.util.List;

public class HotelSearchTest extends BaseTest{

    @DataProvider
    public Object[][] data() throws IOException {
        return ExcelReader.readExcel("testData.xlsx");
    }

    @Test
    public void searchHotelTest() throws IOException {
        ExtentTest test = extentReports.createTest("Search Hotel Test");
        HotelSearchPage hotelSearchPage = new HotelSearchPage(getDriver());
        List<String> hotelNames = hotelSearchPage
                        .setCity("Dubai")
                        .setDates(DateUtils.getFutureDate(2), DateUtils.getFutureDate(5))
                        .setTravellers(2,1)
                        .performSearch().getHotelName();
        test.log(Status.PASS,"Waiting for hotel list", BasePage.getScreenshot(getDriver()));

        Assert.assertEquals(hotelNames.get(0), "Jumeirah Beach Hotel");
        Assert.assertEquals(hotelNames.get(1),"Oasis Beach Tower");
        Assert.assertEquals(hotelNames.get(2), "Rose Rayhaan Rotana");
        Assert.assertEquals(hotelNames.get(3),"Hyatt Regency Perth");
        test.log(Status.PASS,"Assertions passed", BasePage.getScreenshot(getDriver()));
    }

    @Test
    public void HotelSearchWithoutName() throws IOException {
        ExtentTest test = extentReports.createTest("Search Hotel Test Without Name");
        HotelSearchPage hotelSearchPage = new HotelSearchPage(getDriver());
        String noResultHeading = hotelSearchPage
                        .setDates(DateUtils.getFutureDate(2), DateUtils.getFutureDate(5))
                        .setTravellers(0,1)
                        .performSearch()
                        .getnoResultHeading();

        Assert.assertEquals(noResultHeading, "No Results Found");
        test.log(Status.PASS, BasePage.getScreenshot(getDriver()));
    }

    @Test(dataProvider = "data")
    public void searchHotelTestWithDataProvider(String city, String hotel) throws IOException {
        ExtentTest test = extentReports.createTest("Search Hotel Test With Data Provider");
        HotelSearchPage hotelSearchPage = new HotelSearchPage(getDriver());
        List<String> hotelNames = hotelSearchPage
                .setCity(city)
                .setDates(DateUtils.getFutureDate(2), DateUtils.getFutureDate(5))
                .setTravellers(2,1)
                .performSearch()
                .getHotelName();

        Assert.assertEquals(hotelNames.get(0), hotel);
        test.log(Status.PASS, BasePage.getScreenshot(getDriver()));
    }
}
