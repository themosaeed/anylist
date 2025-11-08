package pages;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import java.util.Objects;

public class SplashPage {
    private SHAFT.GUI.WebDriver driver;

    public SplashPage(SHAFT.GUI.WebDriver driver){
        this.driver = driver;
        System.out.println(SHAFT.Properties.platform.targetPlatform());
        if (Objects.equals(SHAFT.Properties.platform.targetPlatform(), "ANDROID")){
            initiateAndroidIds();
        }else{
            initiateIOSidIds();
        }
    }

    //elements
    By getStartedButton;

    public LoginPage moveToLoginScreen(){
        driver.element().click(getStartedButton);
        return new LoginPage(driver);
    }



    private void initiateAndroidIds(){
        getStartedButton = By.id("com.purplecover.anylist:id/first_launch_get_started_button");
    }

    private void initiateIOSidIds() {
    }

}
