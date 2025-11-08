package pages;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidBy;
import io.cucumber.java.ro.Si;
import org.openqa.selenium.By;

import java.util.Objects;

public class ListsPage {
    private SHAFT.GUI.WebDriver driver;

    public ListsPage(SHAFT.GUI.WebDriver driver){
        this.driver = driver;
        System.out.println(SHAFT.Properties.platform.targetPlatform());
        if (Objects.equals(SHAFT.Properties.platform.targetPlatform(), "ANDROID")){
            initiateAndroidIds();
        }else{
            initiateIOSidIds();
        }
    }

    //elements
    private By listsHeaderItem;
    private By allowPermissionButton;
    public static By list(String listName){
        return By.xpath("//*[contains(@text, '" + listName + "')]");
    }

    //actions
    public SingleListPage openList(String listName){
        driver.element().click(list(listName));
        return new SingleListPage(driver);
    }

    public ListsPage allowPermissions(){
        driver.element().click(allowPermissionButton);
        return this;
    }

    //assertions
    public ListsPage assertCorrectLogin(){
        driver.element().assertThat(listsHeaderItem).exists();
        return this;
    }




    private void initiateAndroidIds(){
        listsHeaderItem = AppiumBy.androidUIAutomator("new UiSelector().text(\"Lists\").instance(0)");
        allowPermissionButton = By.id("com.android.permissioncontroller:id/permission_allow_button");
    }

    private void initiateIOSidIds() {
    }
}
