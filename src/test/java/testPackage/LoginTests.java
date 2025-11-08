package testPackage;

import baseTest.BaseTest;
import com.shaft.driver.SHAFT;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.SplashPage;

public class LoginTests extends BaseTest {

    private SHAFT.TestData.JSON loginData;


    @Test(description = "Validate that customer can login Successfully")
    public void validateCorrectLogin(){
        new SplashPage(driver)
                .moveToLoginScreen()
                .performValidLogin(loginData.getTestData("username"),loginData.getTestData("password"))
                .assertCorrectLogin();
    }

    @Test(description = "Validate error message apears when entering wrong credentials ")
    public void validateInvalidLogin(){
        new SplashPage(driver)
                .moveToLoginScreen()
                .performInvalidLogin(loginData.getTestData("username"),loginData.getTestData("invalidPassword"))
                .validateErrorMessageAppearsWhenProvidingWrongCredentials();
    }


    @Test(description = "Validate that customer can give native permissions", groups = {"permissions"})
    public void ValidatePermissions(){
        new SplashPage(driver)
                .moveToLoginScreen()
                .performValidLogin(loginData.getTestData("username"),loginData.getTestData("password"))
                .allowPermissions()
                .assertCorrectLogin();
    }


    @BeforeClass(alwaysRun = true)
    public void beforeMethod() {
        loginData = new SHAFT.TestData.JSON("auth.json");
    }

}