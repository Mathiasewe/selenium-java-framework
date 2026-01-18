package pl.seleniumdemo.tests;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pl.seleniumdemo.model.User;
import pl.seleniumdemo.pages.BasePage;
import pl.seleniumdemo.pages.SignUpPage;
import pl.seleniumdemo.utils.UserFactory;

import java.io.IOException;
import java.util.List;

public class SignUpTest extends BaseTest {

    @Test
    public void signUpTest() throws IOException {
        ExtentTest test = extentReports.createTest("SignUp Test");
        User randomUser = UserFactory.getRandomUser();

        String signUpPage = new SignUpPage(getDriver())
                .openMyAccountLink()
                .clickSighUpBtn()
                .fillSignUpForm(randomUser).signUpBtn()
                .getHeading();

        Assert.assertEquals(signUpPage, "Hi, " + randomUser.getFirstName() + " " + randomUser.getLastName());
        test.log(Status.PASS, BasePage.getScreenshot(getDriver()));
    }

    @Test
    public void signUpEmptyForm() throws IOException {
        ExtentTest test = extentReports.createTest("SignUp Empty Form");
        List<String> visibleAlert = new SignUpPage(getDriver())
                .openMyAccountLink()
                .clickSighUpBtn()
                .signUpBtn()
                .getVisibleAlert();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(visibleAlert.contains("The Email field is required."));
        softAssert.assertTrue(visibleAlert.contains("The Password field is required."));
        softAssert.assertTrue(visibleAlert.contains("The First name field is required."));
        softAssert.assertTrue(visibleAlert.contains("The Last Name field is required."));
        softAssert.assertAll();
        test.log(Status.PASS, BasePage.getScreenshot(getDriver()));
    }

    @Test
    public void signUpInvalidMail() throws IOException {
        ExtentTest test = extentReports.createTest("SignUp Invalid Mail");
        User randomUser = UserFactory.getRandomUser();

        List<String> visibleAlert = new SignUpPage(getDriver())
                .openMyAccountLink()
                .clickSighUpBtn()
                .fillSignUpFormInvalidMail(randomUser)
                .signUpBtn()
                .getVisibleAlert();

        Assert.assertTrue(visibleAlert.contains("The Email field must contain a valid email address."));
        test.log(Status.PASS, BasePage.getScreenshot(getDriver()));
    }
}
