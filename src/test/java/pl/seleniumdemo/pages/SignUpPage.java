package pl.seleniumdemo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pl.seleniumdemo.model.User;

import java.util.List;

public class SignUpPage extends BasePage {

    @FindBy(id = "li_myaccount")
    private List<WebElement> myAccountLinks;

    @FindBy(xpath = "//a[text()='  Sign Up']")
    private List<WebElement> signUpLinks;

    @FindBy(name = "firstname")
    private WebElement firstNameInput;

    @FindBy(name = "lastname")
    private WebElement lastNameInput;

    @FindBy(name = "phone")
    private WebElement mobileNumberInput;

    @FindBy(name = "email")
    private WebElement emailInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(name = "confirmpassword")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[text()=' Sign Up']")
    private WebElement signUpBtn;

    private static final Logger logger = LogManager.getLogger(HotelSearchPage.class);

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    public SignUpPage openMyAccountLink() {
        click(getVisibleElement(myAccountLinks));
        return this;
    }

    public SignUpPage clickSighUpBtn() {
        click(getVisibleElement(signUpLinks));
        return this;
    }

    public void setFirstName(String firstName) {
        firstNameInput.sendKeys(firstName);
    }

    public void setLastName(String lastName) {
        lastNameInput.sendKeys(lastName);
    }

    public void setMobileNumber(String mobileNumber) {
        mobileNumberInput.sendKeys(mobileNumber);
    }

    public void setEmail(String email) {
        emailInput.sendKeys(email);
    }

    public void setPassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void setConfirmPassword(String confirmPassword) {
        confirmPasswordInput.sendKeys(confirmPassword);
    }

    public LoggedUserPage signUpBtn() {
        signUpBtn.click();
        return new LoggedUserPage(driver);
    }


    public SignUpPage fillSignUpForm(User user) {
        logger.info("Filling sign up form with data: " + user.toString());
        setFirstName(user.getFirstName());
        setLastName(user.getLastName());
        setMobileNumber(user.getMobileNumber());
        setEmail(user.getEmail());
        setPassword(user.getPassword());
        setConfirmPassword(user.getPassword());
        return this;
    }


    public SignUpPage fillSignUpFormInvalidMail(User user) {
        logger.info("Filling sign up form with INVALID email. Base user data: " + user.toString());
        setFirstName(user.getFirstName());
        setLastName(user.getLastName());
        setMobileNumber(user.getMobileNumber());
        setEmail("123");
        setPassword(user.getPassword());
        setConfirmPassword(user.getPassword());
        return this;
    }
}
