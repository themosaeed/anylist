package pages;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import java.util.Objects;

public class AmazonPage {

    private SHAFT.GUI.WebDriver driver;

    public AmazonPage(SHAFT.GUI.WebDriver driver){
        this.driver = driver;
        System.out.println(SHAFT.Properties.platform.targetPlatform());
        if (Objects.equals(SHAFT.Properties.platform.targetPlatform(), "ANDROID")){
            initiateAndroidIds();
        }else{
            initiateIOSidIds();
        }
    }

    //elements

    //actions


    //assertions





    private void initiateAndroidIds(){
    }

    private void initiateIOSidIds() {
    }
}
