import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class HotelSearch {

    @Test
    public void searchHotel() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.manage().window().maximize();
        driver.get("http://www.kurs-selenium.pl/demo/");

        WebElement searchBar = driver.findElement(By.xpath("//span[text()='Search by Hotel or City Name']"));
        searchBar.click();
        WebElement typeBar = driver.findElement(By.xpath("//div[@id='select2-drop']//input"));
        typeBar.sendKeys("Dubai");

        WebElement hintLocations = driver.findElement(By.xpath("//span[@class='select2-match']"));
        hintLocations.click();

    }
}
