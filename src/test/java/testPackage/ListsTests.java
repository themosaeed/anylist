package testPackage;

import baseTest.BaseTest;
import com.shaft.driver.SHAFT;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.SplashPage;

public class ListsTests extends BaseTest {

    private SHAFT.TestData.JSON loginData;
    private SHAFT.TestData.JSON listsData;



    @Test(description = "Validate that user can apply filters")
    public void validateCorrectFilterApplication(){
        new SplashPage(driver)
                .moveToLoginScreen()
                .performValidLogin(loginData.getTestData("username"),loginData.getTestData("password"))
                .assertCorrectLogin()
                .openList(listsData.getTestData("listName"))
                .applyFilter(listsData.getTestData("filterName"))
                .assertFilterAppliedCorrectly();
    }


    @Test(description = "Validate that user can checkout")
    public void validateCheckoutFlow() {
        new SplashPage(driver)
                .moveToLoginScreen()
                .performValidLogin(loginData.getTestData("username"),loginData.getTestData("password"))
                .assertCorrectLogin()
                .openList(listsData.getTestData("listName"))
                .purchaseItem();
    }

    @BeforeClass(alwaysRun = true)
    public void beforeMethod() {
        loginData = new SHAFT.TestData.JSON("auth.json");
        listsData = new SHAFT.TestData.JSON("listsData.json");
    }

}
